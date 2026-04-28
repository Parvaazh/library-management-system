package com.example.library.loan;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByStatusOrderByDueDateAsc(LoanStatus status);

    Optional<Loan> findByBookIdAndStatus(Long bookId, LoanStatus status);
}
