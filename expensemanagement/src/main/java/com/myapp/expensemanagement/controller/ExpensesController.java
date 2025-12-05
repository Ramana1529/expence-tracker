package com.myapp.expensemanagement.controller;

import com.myapp.expensemanagement.entity.Expenses;
import com.myapp.expensemanagement.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "http://localhost:3000")
public class ExpensesController {
    @Autowired
    private ExpenseService expenseService;
    @PostMapping
    public Expenses addExpenses(@RequestBody Expenses expenses){
        return expenseService.addExpenses(expenses);
    }
    @GetMapping("/monthly")
    public List<Expenses> getExpensesListByMonth(@RequestParam int year,@RequestParam int month){
        return expenseService.getExpensesListByMonth(year,month);
    }
    @GetMapping("/total/day")
    public Double getTotalByDate(@RequestParam String date){
        return expenseService.getTotalByDate(LocalDate.parse(date));
    }
    @GetMapping("/total/category")
    public Double getTotalByCategory(@RequestParam String category){
        return expenseService.getTotalByCategory(category);
    }
    @GetMapping("/total/dates")
    public Double getTotalByDateRange(@RequestParam String start, @RequestParam String end) {
        return expenseService.getTotalByDateRange(LocalDate.parse(start), LocalDate.parse(end));
    }
    @GetMapping("/total/comment/dates")
    public Double getTotalByCategoryAndDateRange(@RequestParam String category, @RequestParam String start, @RequestParam String end) {
        return expenseService.getTotalByCategoryAndDateRange(category, LocalDate.parse(start), LocalDate.parse(end));
    }
}
