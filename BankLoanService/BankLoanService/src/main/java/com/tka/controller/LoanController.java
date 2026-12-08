package com.tka.controller;
import com.tka.dto.LoanForm;
import com.tka.model.*;
import com.tka.services.LoanService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/customer/loans")
public class LoanController {
    @Autowired private LoanService loanService;
    @GetMapping("/apply")
    public String applyPage(@RequestParam(required=false) LoanType type, Model model) {
        LoanForm form = new LoanForm(); form.setLoanType(type); model.addAttribute("loanForm", form);
        model.addAttribute("loanTypes", LoanType.values()); return "apply-loan";
    }
    @PostMapping("/apply")
    public String apply(@SessionAttribute("userId") Long id, @Valid @ModelAttribute("loanForm") LoanForm form,
                        BindingResult result, Model model, RedirectAttributes redirect) {
        model.addAttribute("loanTypes", LoanType.values());
        if (result.hasErrors()) { model.addAttribute("errors", result.getAllErrors()); return "apply-loan"; }
        try {
            LoanApplication loan = loanService.apply(id, form);
            redirect.addFlashAttribute("success", "Application submitted successfully."); return "redirect:/customer/loans/" + loan.getId();
        } catch (IllegalArgumentException ex) { model.addAttribute("error", ex.getMessage()); return "apply-loan"; }
    }
    @GetMapping public String myLoans(@SessionAttribute("userId") Long id, Model model) {
        model.addAttribute("loans", loanService.getCustomerLoans(id)); return "my-loans";
    }
    @GetMapping("/{id}") public String detail(@PathVariable Long id, @SessionAttribute("userId") Long customerId, Model model) {
        model.addAttribute("loan", loanService.getCustomerLoan(id, customerId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)));
        model.addAttribute("adminView", false); return "loan-detail";
    }
    @PostMapping("/{id}/cancel") public String cancel(@PathVariable Long id, @SessionAttribute("userId") Long customerId, RedirectAttributes redirect) {
        try { loanService.cancel(id, customerId); redirect.addFlashAttribute("success", "Application cancelled."); }
        catch (IllegalArgumentException | ObjectOptimisticLockingFailureException ex) { redirect.addFlashAttribute("error", "Application could not be cancelled. It may already have been reviewed."); }
        return "redirect:/customer/loans";
    }
}
