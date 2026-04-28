package com.example.library.loan;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import com.example.library.book.Book;
import com.example.library.book.BookService;
import com.example.library.book.BookStatus;
import com.example.library.member.Member;
import com.example.library.member.MemberService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LoanService {

    private static final BigDecimal DAILY_FINE = BigDecimal.valueOf(5);

    private final LoanRepository loanRepository;
    private final BookService bookService;
    private final MemberService memberService;

    public LoanService(LoanRepository loanRepository, BookService bookService, MemberService memberService) {
        this.loanRepository = loanRepository;
        this.bookService = bookService;
        this.memberService = memberService;
    }

    public List<Loan> findAll() {
        return loanRepository.findAll();
    }

    public List<Loan> findActiveLoans() {
        return loanRepository.findByStatusOrderByDueDateAsc(LoanStatus.ACTIVE);
    }

    @Transactional
    public Loan issueBook(long bookId, long memberId, LocalDate dueDate) {
        Book book = bookService.findById(bookId);
        if (book.getStatus() != BookStatus.AVAILABLE) {
            throw new IllegalStateException("This book is already issued");
        }

        Member member = memberService.findById(memberId);
        LocalDate issueDate = LocalDate.now();
        LocalDate finalDueDate = dueDate == null ? issueDate.plusDays(14) : dueDate;

        book.markIssued();
        Loan loan = new Loan(book, member, issueDate, finalDueDate);
        return loanRepository.save(loan);
    }

    @Transactional
    public BigDecimal returnBook(long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found"));

        LocalDate returnDate = LocalDate.now();
        BigDecimal fine = calculateFine(loan.getDueDate(), returnDate);
        loan.markReturned(returnDate, fine);
        loan.getBook().markAvailable();
        return fine;
    }

    public BigDecimal calculateFine(LocalDate dueDate, LocalDate returnDate) {
        long lateDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return lateDays > 0 ? DAILY_FINE.multiply(BigDecimal.valueOf(lateDays)) : BigDecimal.ZERO;
    }

    public long countActive() {
        return loanRepository.findByStatusOrderByDueDateAsc(LoanStatus.ACTIVE).size();
    }

    public long countOverdue() {
        return findActiveLoans().stream().filter(Loan::isOverdue).count();
    }
}
