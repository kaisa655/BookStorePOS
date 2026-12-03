package com.bookstore.web;

import com.bookstore.dao.BookDao;
import com.bookstore.dao.SaleDao;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.sql.SQLException;

@Controller
public class DashboardController {
    private final BookDao bookDao;
    private final SaleDao saleDao;

    public DashboardController(BookDao bookDao, SaleDao saleDao) {
        this.bookDao = bookDao;
        this.saleDao = saleDao;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) throws SQLException {
        var books = bookDao.findAll();
        model.addAttribute("bookCount", books.size());
        model.addAttribute("stockCount", books.stream().mapToInt(book -> book.getStock()).sum());
        model.addAttribute("recentSales", saleDao.findSales());
        model.addAttribute("lowStock", books.stream()
                .filter(book -> book.getStock() <= 3)
                .toList());
        return "dashboard";
    }
}
