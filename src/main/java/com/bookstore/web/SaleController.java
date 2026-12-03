package com.bookstore.web;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bookstore.dao.BookDao;
import com.bookstore.dao.SaleDao;
import com.bookstore.model.SaleItem;
import com.bookstore.service.SaleService;

@Controller
@RequestMapping("/sales")
public class SaleController {
    private final BookDao bookDao;
    private final SaleDao saleDao;
    private final SaleService saleService;

    public SaleController(BookDao bookDao, SaleDao saleDao, SaleService saleService) {
        this.bookDao = bookDao;
        this.saleDao = saleDao;
        this.saleService = saleService;
    }

    @GetMapping
    public String list(Model model) throws SQLException {
        model.addAttribute("sales", saleDao.findSales());
     return "sales";
    }

    @GetMapping("/new")
    public String form(Model model) throws SQLException {
        loadBooks(model);
        return "sale-form";
    }

    @PostMapping
    public String create(@RequestParam(name = "bookIds", required = false) List<Integer> bookIds,
                         @RequestParam(name = "quantities", required = false) List<Integer> quantities,
                         Model model) throws SQLException {
        try {
            if (bookIds == null || quantities == null || bookIds.isEmpty()
                    || bookIds.size() != quantities.size()) {
                throw new IllegalArgumentException("Agrega al menos un libro e indica su cantidad.");
            }

            List<SaleItem> items = new ArrayList<>();
            for (int i = 0; i < bookIds.size(); i++) {
                int bookId = bookIds.get(i);
                int quantity = quantities.get(i);
                var book = bookDao.findById(bookId)
                        .orElseThrow(() -> new IllegalArgumentException("Selecciona un libro válido."));
                items.add(new SaleItem(book.getId(), book.getTitle(), quantity, book.getPrice()));
            }

            saleService.registerSale(items);
            return "redirect:/sales?created";
        } catch (IllegalArgumentException exception) {
            model.addAttribute("error", exception.getMessage());
            loadBooks(model);
            return "sale-form";
        }
    }

    private void loadBooks(Model model) throws SQLException {
        model.addAttribute("books", bookDao.findAll());
    }
}
