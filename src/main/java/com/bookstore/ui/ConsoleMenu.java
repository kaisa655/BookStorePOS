package com.bookstore.ui;

import com.bookstore.dao.BookDao;
import com.bookstore.dao.SaleDao;
import com.bookstore.model.Book;
import com.bookstore.model.SaleItem;
import com.bookstore.service.BookService;
import com.bookstore.service.SaleService;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Interfaz de usuario de consola. */
public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final BookService bookService;
    private final SaleService saleService;
    private final BookDao bookDao;
    private final SaleDao saleDao;

    public ConsoleMenu(BookService bookService, SaleService saleService, BookDao bookDao, SaleDao saleDao) {
        this.bookService = bookService;
        this.saleService = saleService;
        this.bookDao = bookDao;
        this.saleDao = saleDao;
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n===== BOOKSTORE POS =====");
            System.out.println("1. Registrar libro");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Buscar libro");
            System.out.println("4. Actualizar libro");
            System.out.println("5. Eliminar libro");
            System.out.println("6. Registrar venta");
            System.out.println("7. Historial de ventas");
            System.out.println("0. Salir");
            int option = readInt("Selecciona una opción: ");
            try {
                switch (option) {
                    case 1 -> addBook();
                    case 2 -> listBooks();
                    case 3 -> searchBook();
                    case 4 -> updateBook();
                    case 5 -> deleteBook();
                    case 6 -> registerSale();
                    case 7 -> showSales();
                    case 0 -> running = false;
                    default -> System.out.println("Opción no válida.");
                }
            } catch (SQLException | IllegalArgumentException exception) {
                System.out.println("No se pudo completar la operación: " + exception.getMessage());
            }
        }
        System.out.println("Gracias por utilizar BookStore POS.");
    }

    private void addBook() throws SQLException {
        String isbn = readText("ISBN: ");
        String title = readText("Título: ");
        String author = readText("Autor: ");
        double price = readDouble("Precio: ");
        int stock = readInt("Existencias: ");
        int id = bookService.addBook(new Book(isbn, title, author, price, stock));
        System.out.println("Libro registrado con ID " + id);
    }

    private void listBooks() throws SQLException {
        List<Book> books = bookService.getAllBooks();
        if (books.isEmpty()) System.out.println("No hay libros registrados.");
        books.forEach(System.out::println);
    }

    private void searchBook() throws SQLException {
        String term = readText("Escribe el título o ISBN: ");
        List<Book> results = bookService.searchBooks(term);
        if (results.isEmpty()) System.out.println("No se encontraron resultados.");
        results.forEach(System.out::println);
    }

    private void updateBook() throws SQLException {
        int id = readInt("ID del libro: ");
        Book old = bookDao.findById(id).orElseThrow(() -> new IllegalArgumentException("Libro no encontrado."));
        String isbn = readText("Nuevo ISBN: ");
        String title = readText("Nuevo título: ");
        String author = readText("Nuevo autor: ");
        double price = readDouble("Nuevo precio: ");
        int stock = readInt("Nuevas existencias: ");
        boolean updated = bookService.updateBook(new Book(id, isbn, title, author, price, stock));
        System.out.println(updated ? "Libro actualizado." : "No se realizaron cambios.");
    }

    private void deleteBook() throws SQLException {
        int id = readInt("ID del libro que deseas eliminar: ");
        System.out.println(bookService.deleteBook(id) ? "Libro eliminado." : "No se encontró el libro.");
    }

    private void registerSale() throws SQLException {
        listBooks();
        List<SaleItem> items = new ArrayList<>();
        boolean adding = true;
        while (adding) {
            int id = readInt("ID del libro (0 para terminar): ");
            if (id == 0) break;
            Book book = bookDao.findById(id).orElseThrow(() -> new IllegalArgumentException("Libro no encontrado."));
            int quantity = readInt("Cantidad: ");
            items.add(new SaleItem(book.getId(), book.getTitle(), quantity, book.getPrice()));
            adding = readText("¿Agregar otro libro? (s/n): ").equalsIgnoreCase("s");
        }
        double total = SaleService.calculateTotal(items);
        System.out.printf("Total de la venta: $%.2f%n", total);
        if (readText("¿Confirmar venta? (s/n): ").equalsIgnoreCase("s")) {
            int saleId = saleService.registerSale(items);
            System.out.println("Venta registrada. Folio: " + saleId);
        } else {
            System.out.println("Venta cancelada.");
        }
    }

    private void showSales() throws SQLException {
        List<String> sales = saleDao.findSales();
        if (sales.isEmpty()) System.out.println("Todavía no hay ventas.");
        sales.forEach(System.out::println);
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            try { return Integer.parseInt(readText(prompt)); }
            catch (NumberFormatException exception) { System.out.println("Ingresa un número entero válido."); }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try { return Double.parseDouble(readText(prompt)); }
            catch (NumberFormatException exception) { System.out.println("Ingresa una cantidad numérica válida."); }
        }
    }
}
