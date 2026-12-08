package com.tka.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="loan_applications")
public class LoanApplication {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="customer_id", nullable=false)
    private Customer customer;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=20)
    private LoanType loanType;
    @Column(nullable=false, precision=14, scale=2)
    private BigDecimal amount;
    @Column(nullable=false)
    private int tenureMonths;
    @Column(nullable=false, precision=5, scale=2)
    private BigDecimal annualInterestRate;
    @Column(nullable=false, precision=14, scale=2)
    private BigDecimal monthlyIncome;
    @Column(nullable=false, precision=14, scale=2)
    private BigDecimal emi;
    @Column(nullable=false, precision=14, scale=2)
    private BigDecimal totalPayable;
    @Column(nullable=false, length=250)
    private String purpose;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=20)
    private LoanStatus status = LoanStatus.PENDING;
    @Column(nullable=false)
    private LocalDateTime appliedAt;
    private LocalDateTime reviewedAt;
    @Column(length=250)
    private String remarks;
    @Version
    private Long version;
    public BigDecimal getTotalInterest() { return totalPayable.subtract(amount); }


    public LoanApplication() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public LoanType getLoanType() { return loanType; }
    public void setLoanType(LoanType loanType) { this.loanType = loanType; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public int getTenureMonths() { return tenureMonths; }
    public void setTenureMonths(int tenureMonths) { this.tenureMonths = tenureMonths; }
    public BigDecimal getAnnualInterestRate() { return annualInterestRate; }
    public void setAnnualInterestRate(BigDecimal annualInterestRate) { this.annualInterestRate = annualInterestRate; }
    public BigDecimal getMonthlyIncome() { return monthlyIncome; }
    public void setMonthlyIncome(BigDecimal monthlyIncome) { this.monthlyIncome = monthlyIncome; }
    public BigDecimal getEmi() { return emi; }
    public void setEmi(BigDecimal emi) { this.emi = emi; }
    public BigDecimal getTotalPayable() { return totalPayable; }
    public void setTotalPayable(BigDecimal totalPayable) { this.totalPayable = totalPayable; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public LoanStatus getStatus() { return status; }
    public void setStatus(LoanStatus status) { this.status = status; }
    public LocalDateTime getAppliedAt() { return appliedAt; }
    public void setAppliedAt(LocalDateTime appliedAt) { this.appliedAt = appliedAt; }
    public LocalDateTime getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(LocalDateTime reviewedAt) { this.reviewedAt = reviewedAt; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}
