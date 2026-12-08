package com.tka.repo;
import com.tka.model.*;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
public interface LoanRepo extends JpaRepository<LoanApplication, Long> {
    @EntityGraph(attributePaths="customer")
    List<LoanApplication> findByCustomerIdOrderByAppliedAtDesc(Long customerId);
    @EntityGraph(attributePaths="customer")
    List<LoanApplication> findAllByOrderByAppliedAtDesc();
    @EntityGraph(attributePaths="customer")
    List<LoanApplication> findByStatusOrderByAppliedAtDesc(LoanStatus status);
    @EntityGraph(attributePaths="customer")
    Optional<LoanApplication> findByIdAndCustomerId(Long id, Long customerId);
    @EntityGraph(attributePaths="customer")
    Optional<LoanApplication> findOneById(Long id);
    long countByStatus(LoanStatus status);
    long countByCustomerIdAndStatus(Long customerId, LoanStatus status);
}
