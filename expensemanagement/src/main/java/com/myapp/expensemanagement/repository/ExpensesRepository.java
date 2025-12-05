package com.myapp.expensemanagement.repository;

import com.myapp.expensemanagement.entity.Expenses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpensesRepository extends JpaRepository<Expenses, Long> {

    //  Get list of expenses by month (date range)
    List<Expenses> findByDateBetween(LocalDate start, LocalDate end);

    // Get total amount by date range
    @Query("SELECT SUM(e.amount) FROM Expenses e WHERE e.date BETWEEN :start AND :end")
    Double findTotalByDateRange(LocalDate start, LocalDate end);

    //  Get total amount for single day
    @Query("SELECT SUM(e.amount) FROM Expenses e WHERE e.date = :date")
    Double findTotalByDate(LocalDate date);

    //  Get all expenses by comment/category name
    List<Expenses> findByCategoryContainingIgnoreCase(String category);

    // Get total by comment/category + date range
    @Query("SELECT SUM(e.amount) FROM Expenses e " +
            "WHERE e.category LIKE %:category% AND e.date BETWEEN :start AND :end")
    Double findTotalByCategoryAndDateRange(String category, LocalDate start, LocalDate end);
}
