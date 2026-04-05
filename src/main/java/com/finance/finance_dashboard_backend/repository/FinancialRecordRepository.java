package com.finance.finance_dashboard_backend.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import com.finance.finance_dashboard_backend.entity.FinancialRecord;
import com.finance.finance_dashboard_backend.entity.User;



@Repository
public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long>{
	
	
    List<FinancialRecord> findByUser(User user);

    
    List<FinancialRecord> findByDateBetween(LocalDate start, LocalDate end);

 
    List<FinancialRecord> findByCategory(String category);

  
    List<FinancialRecord> findByType(String type);

   
    List<FinancialRecord> findByUserAndDateBetweenAndCategoryAndType(
            User user,
            LocalDate start,
            LocalDate end,
            String category,
            String type
    );

   
    @Query("SELECT COALESCE(SUM(fr.amount),0) FROM FinancialRecord fr WHERE fr.type = 'INCOME'")
    Double getTotalIncome();

   
    @Query("SELECT COALESCE(SUM(fr.amount),0) FROM FinancialRecord fr WHERE fr.type = 'EXPENSE'")
    Double getTotalExpense();

    
    @Query("SELECT fr.category, SUM(fr.amount) FROM FinancialRecord fr GROUP BY fr.category")
    List<Object[]> getCategorySummary();

  
    @Query("SELECT FUNCTION('DATE_FORMAT', fr.date, '%Y-%m'), SUM(fr.amount) " +
           "FROM FinancialRecord fr GROUP BY FUNCTION('DATE_FORMAT', fr.date, '%Y-%m')")
    List<Object[]> getMonthlyTrends();


    List<FinancialRecord> findTop5ByOrderByDateDesc();

    
    @Query("SELECT FUNCTION('YEARWEEK', fr.date), SUM(fr.amount) " +
           "FROM FinancialRecord fr GROUP BY FUNCTION('YEARWEEK', fr.date)")
    List<Object[]> getWeeklyTrends();
   
}
