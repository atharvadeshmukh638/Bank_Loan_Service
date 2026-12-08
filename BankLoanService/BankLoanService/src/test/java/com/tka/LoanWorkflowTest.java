package com.tka;

import com.tka.model.LoanStatus;
import com.tka.repo.CustomerRepo;
import com.tka.repo.LoanRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:bankloan_test;DB_CLOSE_DELAY=-1", "spring.jpa.hibernate.ddl-auto=create-drop", "bank.admin.username=admin", "bank.admin.password=Admin@123", "bank.demo.seed=true"})
@AutoConfigureMockMvc
class LoanWorkflowTest {
    @Autowired MockMvc mvc;
    @Autowired CustomerRepo customers;
    @Autowired LoanRepo loans;

    private MockHttpSession visit(String path) throws Exception {
        return (MockHttpSession) mvc.perform(get(path)).andExpect(status().isOk()).andReturn().getRequest().getSession(false);
    }
    private String token(MockHttpSession session) { return (String) session.getAttribute("csrfToken"); }
    private MockHttpSession login(String path, String user, String pass, String redirect) throws Exception {
        MockHttpSession before = visit(path);
        MvcResult result = mvc.perform(post(path).session(before).param("_csrf", token(before)).param("username",user).param("password",pass))
                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl(redirect)).andReturn();
        MockHttpSession after = (MockHttpSession) result.getRequest().getSession(false);
        mvc.perform(get(redirect).session(after)).andExpect(status().isOk());
        return after;
    }
    @Test void registerApplyApproveTrackAndCheckAccess() throws Exception {
        mvc.perform(get("/customer/home")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/login"));
        mvc.perform(post("/register")).andExpect(status().isForbidden());
        MockHttpSession registration = visit("/register");
        mvc.perform(post("/register").session(registration).param("_csrf",token(registration))
                .param("name","Test Customer").param("email","testuser@example.com").param("mobile","9876543210")
                .param("username","testuser").param("password","Test@123").param("confirmPassword","Test@123"))
                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/login"));
        assertNotEquals("Test@123", customers.findByUsername("testuser").orElseThrow().getPassword());
        MockHttpSession customer = login("/login","testuser","Test@123","/customer/home");
        mvc.perform(get("/admin/home").session(customer)).andExpect(status().isForbidden());
        mvc.perform(post("/customer/loans/apply").session(customer).param("_csrf",token(customer))
                .param("loanType","PERSONAL").param("amount","100000").param("tenureMonths","12")
                .param("monthlyIncome","50000").param("purpose","Classroom demonstration"))
                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrlPattern("/customer/loans/*"));
        Long customerId = customers.findByUsername("testuser").orElseThrow().getId();
        Long id = loans.findByCustomerIdOrderByAppliedAtDesc(customerId).get(0).getId();
        assertEquals(LoanStatus.PENDING,loans.findById(id).orElseThrow().getStatus());
        MockHttpSession other = login("/login","demo","Demo@123","/customer/home");
        mvc.perform(get("/customer/loans/"+id).session(other)).andExpect(status().isNotFound());
        mvc.perform(post("/customer/loans/"+id+"/cancel").session(other).param("_csrf",token(other))).andExpect(status().is3xxRedirection());
        assertEquals(LoanStatus.PENDING,loans.findById(id).orElseThrow().getStatus());
        MockHttpSession admin = login("/admin/login","admin","Admin@123","/admin/home");
        mvc.perform(get("/admin/loans/"+id).session(admin)).andExpect(status().isOk()).andExpect(view().name("loan-detail"));
        mvc.perform(post("/admin/loans/"+id+"/review").session(admin).param("_csrf",token(admin)).param("decision","REJECTED").param("remarks",""))
                .andExpect(status().is3xxRedirection());
        assertEquals(LoanStatus.PENDING,loans.findById(id).orElseThrow().getStatus());
        mvc.perform(post("/admin/loans/"+id+"/review").session(admin).param("_csrf",token(admin)).param("decision","APPROVED").param("remarks","Approved for demo"))
                .andExpect(status().is3xxRedirection());
        assertEquals(LoanStatus.APPROVED,loans.findById(id).orElseThrow().getStatus());
        mvc.perform(get("/customer/loans/"+id).session(customer)).andExpect(status().isOk()).andExpect(view().name("loan-detail"));
        mvc.perform(post("/customer/loans/"+id+"/cancel").session(customer).param("_csrf",token(customer))).andExpect(status().is3xxRedirection());
        assertEquals(LoanStatus.APPROVED,loans.findById(id).orElseThrow().getStatus());
        mvc.perform(post("/logout").session(customer).param("_csrf",token(customer))).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/"));
    }
}
