package com.tka.services;
import com.tka.dto.LoanForm;
import com.tka.model.*;
import com.tka.repo.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LoanService {
    @Autowired private LoanRepo loanRepo;
    @Autowired private CustomerRepo customerRepo;

    @Transactional
    public LoanApplication apply(Long customerId, LoanForm form) {
        Customer customer = customerRepo.findById(customerId).filter(c -> c.getRole()==Role.CUSTOMER)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found."));
        LoanType type = form.getLoanType();
        BigDecimal amount = form.getAmount();
        int months = form.getTenureMonths();
        if (amount.compareTo(type.getMinimumAmount()) < 0 || amount.compareTo(type.getMaximumAmount()) > 0)
            throw new IllegalArgumentException("Amount is outside the selected loan's limits.");
        if (months < type.getMinMonths() || months > type.getMaxMonths())
            throw new IllegalArgumentException("Tenure is outside the selected loan's limits.");
        LoanApplication loan = new LoanApplication();
        loan.setCustomer(customer); loan.setLoanType(type); loan.setAmount(amount);
        loan.setTenureMonths(months); loan.setMonthlyIncome(form.getMonthlyIncome());
        loan.setPurpose(form.getPurpose().trim()); loan.setAnnualInterestRate(type.getAnnualRate());
        loan.setEmi(EmiCalculator.calculate(amount, type.getAnnualRate(), months));
        loan.setTotalPayable(EmiCalculator.total(loan.getEmi(), months));
        loan.setStatus(LoanStatus.PENDING); loan.setAppliedAt(LocalDateTime.now());
        return loanRepo.save(loan);
    }
    public List<LoanApplication> getCustomerLoans(Long customerId) { return loanRepo.findByCustomerIdOrderByAppliedAtDesc(customerId); }
    public Optional<LoanApplication> getCustomerLoan(Long id, Long customerId) { return loanRepo.findByIdAndCustomerId(id, customerId); }
    public Optional<LoanApplication> getLoan(Long id) { return loanRepo.findOneById(id); }
    public List<LoanApplication> getAllLoans(LoanStatus status) {
        return status == null ? loanRepo.findAllByOrderByAppliedAtDesc() : loanRepo.findByStatusOrderByAppliedAtDesc(status);
    }
    public long count(LoanStatus status) { return loanRepo.countByStatus(status); }
    public long countCustomer(Long id, LoanStatus status) { return loanRepo.countByCustomerIdAndStatus(id, status); }
    @Transactional
    public void review(Long id, LoanStatus decision, String remarks) {
        if (decision != LoanStatus.APPROVED && decision != LoanStatus.REJECTED) throw new IllegalArgumentException("Invalid decision.");
        String note = remarks == null ? "" : remarks.trim();
        if (note.length() > 250) throw new IllegalArgumentException("Remarks must not exceed 250 characters.");
        if (decision == LoanStatus.REJECTED && note.isBlank()) throw new IllegalArgumentException("Enter a reason for rejection.");
        LoanApplication loan = loanRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Loan not found."));
        requirePending(loan);
        loan.setStatus(decision); loan.setRemarks(note); loan.setReviewedAt(LocalDateTime.now());
        loanRepo.save(loan);
    }
    @Transactional
    public void cancel(Long id, Long customerId) {
        LoanApplication loan = loanRepo.findByIdAndCustomerId(id, customerId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found."));
        requirePending(loan);
        loan.setStatus(LoanStatus.CANCELLED); loan.setRemarks("Cancelled by customer.");
        loan.setReviewedAt(LocalDateTime.now()); loanRepo.save(loan);
    }
    private void requirePending(LoanApplication loan) {
        if (loan.getStatus() != LoanStatus.PENDING) throw new IllegalArgumentException("Only pending applications can be changed.");
    }
}
