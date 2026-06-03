package com.politicaldashboard.repository;

import com.politicaldashboard.model.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {
    
    Optional<Budget> findByCategoryIgnoreCase(String category);

    @Query("SELECT SUM(b.totalAllocated) FROM Budget b")
    BigDecimal sumTotalAllocated();

    @Query("SELECT SUM(b.totalSpent) FROM Budget b")
    BigDecimal sumTotalSpent();
}
