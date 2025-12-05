package com.myapp.expensemanagement.service;

import com.myapp.expensemanagement.entity.Expenses;
import com.myapp.expensemanagement.repository.ExpensesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class ExpenseService {
    @Autowired
    private ExpensesRepository expensesRrepository;

    public Expenses addExpenses(Expenses expenses){
        return expensesRrepository.save(expenses);
    }
    public List<Expenses> getExpensesListByMonth(int year,int month){
        YearMonth ym = YearMonth.of(year,month);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();
        return expensesRrepository.findByDateBetween(start,end);
    }
    public Double getTotalByDate(LocalDate date){
        Double Total = expensesRrepository.findTotalByDate(date);
        return Total!=null?Total:0.0;
    }
    public Double getTotalByCategory(String category){
        List<Expenses> list= expensesRrepository.findByCategoryContainingIgnoreCase(category);
        return list.stream().mapToDouble(Expenses::getAmount).sum();
    }
    public Double getTotalByDateRange(LocalDate start, LocalDate end) {
        Double total = expensesRrepository.findTotalByDateRange(start, end);
        return total != null ? total : 0.0;
    }
    public Double getTotalByCategoryAndDateRange(String category, LocalDate start, LocalDate end){
        Double total = expensesRrepository.findTotalByCategoryAndDateRange(category,start,end);
        return total != null ? total : 0.0;
    }
}
