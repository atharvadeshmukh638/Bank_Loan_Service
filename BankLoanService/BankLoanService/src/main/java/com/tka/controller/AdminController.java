package com.tka.controller;
import com.tka.model.*;
import com.tka.services.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired private CustomerService customerService;
    @Autowired private LoanService loanService;
    @GetMapping("/login") public String loginPage(Model model) { model.addAttribute("adminLogin", true); return "login"; }
    @PostMapping("/login") public String verifyLogin(@RequestParam String username, @RequestParam String password, HttpServletRequest request, Model model) {
        var admin = customerService.verifyLogin(username, password, Role.ADMIN);
        if (admin.isEmpty()) { model.addAttribute("error", "Invalid admin credentials."); model.addAttribute("adminLogin", true); return "login"; }
        CustomerController.startSession(request, admin.get()); return "redirect:/admin/home";
    }
    @GetMapping("/home") public String home(@RequestParam(required=false) LoanStatus status, Model model) {
        model.addAttribute("loans", loanService.getAllLoans(status)); model.addAttribute("selectedStatus", status);
        model.addAttribute("statuses", LoanStatus.values());
        model.addAttribute("pending", loanService.count(LoanStatus.PENDING)); model.addAttribute("approved", loanService.count(LoanStatus.APPROVED));
        model.addAttribute("rejected", loanService.count(LoanStatus.REJECTED)); model.addAttribute("cancelled", loanService.count(LoanStatus.CANCELLED));
        return "admin-home";
    }
    @GetMapping("/loans/{id}") public String details(@PathVariable Long id, Model model) {
        model.addAttribute("loan", loanService.getLoan(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)));
        model.addAttribute("adminView", true); return "loan-detail";
    }
    @PostMapping("/loans/{id}/review") public String review(@PathVariable Long id, @RequestParam LoanStatus decision,
                           @RequestParam(required=false) String remarks, RedirectAttributes redirect) {
        try { loanService.review(id, decision, remarks); redirect.addFlashAttribute("success", "Decision saved successfully."); }
        catch (IllegalArgumentException ex) { redirect.addFlashAttribute("error", ex.getMessage()); }
        catch (ObjectOptimisticLockingFailureException ex) { redirect.addFlashAttribute("error", "Another review changed this loan. Refresh and try again."); }
        return "redirect:/admin/loans/" + id;
    }
}
