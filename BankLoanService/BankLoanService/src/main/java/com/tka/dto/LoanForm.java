package com.tka.dto;
import com.tka.model.LoanType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public class LoanForm {
    @NotNull private LoanType loanType;
    @NotNull @DecimalMin("10000.00") @DecimalMax("10000000.00") @Digits(integer=8,fraction=2)
    private BigDecimal amount;
    @NotNull @Min(6) @Max(240)
    private Integer tenureMonths;
    @NotNull @DecimalMin("1.00") @DecimalMax("100000000.00") @Digits(integer=9,fraction=2)
    private BigDecimal monthlyIncome;
    @NotBlank @Size(max=250)
    private String purpose;


    public LoanForm() {}
    public LoanType getLoanType() { return loanType; }
    public void setLoanType(LoanType loanType) { this.loanType = loanType; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Integer getTenureMonths() { return tenureMonths; }
    public void setTenureMonths(Integer tenureMonths) { this.tenureMonths = tenureMonths; }
    public BigDecimal getMonthlyIncome() { return monthlyIncome; }
    public void setMonthlyIncome(BigDecimal monthlyIncome) { this.monthlyIncome = monthlyIncome; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
}
