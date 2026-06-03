package com.politicaldashboard.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

@Entity
@Table(name = "budget")
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Category is required")
    @Size(max = 100, message = "Category must be less than 100 characters")
    @Column(nullable = false, unique = true)
    private String category;

    @NotNull(message = "Total allocated budget is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Total allocated must be non-negative")
    @Column(name = "total_allocated", precision = 15, scale = 2, nullable = false)
    private BigDecimal totalAllocated;

    @NotNull(message = "Total spent is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Total spent must be non-negative")
    @Column(name = "total_spent", precision = 15, scale = 2, nullable = false)
    private BigDecimal totalSpent = BigDecimal.ZERO;

    @NotBlank(message = "Fiscal year is required")
    @Size(max = 9, message = "Fiscal year format must be like 'YYYY-YYYY'")
    @Column(name = "fiscal_year", nullable = false)
    private String fiscalYear;

    // Constructors
    public Budget() {}

    public Budget(String category, BigDecimal totalAllocated, BigDecimal totalSpent, String fiscalYear) {
        this.category = category;
        this.totalAllocated = totalAllocated;
        this.totalSpent = totalSpent;
        this.fiscalYear = fiscalYear;
    }

    // Helper method to get utilization %
    public int getUtilizationPercentage() {
        if (totalAllocated == null || totalAllocated.compareTo(BigDecimal.ZERO) == 0) {
            return 0;
        }
        return totalSpent.multiply(new BigDecimal(100))
                .divide(totalAllocated, 0, java.math.RoundingMode.HALF_UP)
                .intValue();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getTotalAllocated() {
        return totalAllocated;
    }

    public void setTotalAllocated(BigDecimal totalAllocated) {
        this.totalAllocated = totalAllocated;
    }

    public BigDecimal getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(BigDecimal totalSpent) {
        this.totalSpent = totalSpent;
    }

    public String getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(String fiscalYear) {
        this.fiscalYear = fiscalYear;
    }
}
