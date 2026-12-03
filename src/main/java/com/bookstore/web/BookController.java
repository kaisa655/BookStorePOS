package com.bookstore.web;

import com.bookstore.dao.BookDao;
import com.bookstore.model.Book;
import com.bookstore.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookDao bookDao;
    private final BookService bookService;

    public BookController(BookDao bookDao, BookService bookService) {
        this.bookDao = bookDao;
        this.bookService = bookService;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "") String q, Model model) throws SQLException {
        model.addAttribute("books", q.isBlank()
                ? bookService.getAllBooks()
                : bookService.searchBooks(q));
        model.addAttribute("q", q);
        return "books";
    }

    @GetMapping("/new")
    public String createForm() {
        return "book-form";
    }

    @PostMapping
    public String create(@RequestParam String title,
                         @RequestParam String author,
                         @RequestParam double price,
                         @RequestParam int stock,
                         Model model) {
        Book book = new Book(title.trim(), author.trim(), price, stock);
        try {
            bookService.addBook(book);
            return "redirect:/books?created";
        } catch (IllegalArgumentException | SQLException exception) {
            model.addAttribute("error", userMessage(exception));
            model.addAttribute("title", title);
            model.addAttribute("author", author);
            model.addAttribute("price", price);
            model.addAttribute("stock", stock);
            return "book-form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable int id, Model model) throws SQLException {
        var book = bookDao.findById(id);
        if (book.isEmpty()) {
            return "redirect:/books?notfound";
        }
        model.addAttribute("book", book.get());
        return "book-edit";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable int id,
                         @RequestParam String title,
                         @RequestParam String author,
                         @RequestParam double price,
                         @RequestParam int stock,
                         Model model) {
        Book book = new Book(id, title.trim(), author.trim(), price, stock);
        try {
            if (!bookService.updateBook(book)) {
                return "redirect:/books?notfound";
            }
            return "redirect:/books?updated";
        } catch (IllegalArgumentException | SQLException exception) {
            model.addAttribute("error", userMessage(exception));
            model.addAttribute("book", book);
            return "book-edit";
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable int id) {
        try {
            return bookService.deleteBook(id)
                    ? "redirect:/books?deleted"
                    : "redirect:/books?notfound";
        } catch (IllegalArgumentException | SQLException exception) {
            return "redirect:/books?error";
        }
    }

    private String userMessage(Exception exception) {
        return exception instanceof IllegalArgumentException
                ? exception.getMessage()
                : "No se pudo guardar el libro. Verifica que el ISBN no esté registrado.";
    }
}
