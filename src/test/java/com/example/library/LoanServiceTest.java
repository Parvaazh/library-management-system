package com.example.library;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.library.book.BookService;
import com.example.library.loan.LoanRepository;
import com.example.library.loan.LoanService;
import com.example.library.member.MemberService;

import org.junit.jupiter.api.Test;

class LoanServiceTest {

    private final LoanService loanService = new LoanService(
            mock(LoanRepository.class),
            mock(BookService.class),
            mock(MemberService.class));

    @Test
    void calculatesFineOnlyForLateReturns() {
        assertThat(loanService.calculateFine(LocalDate.of(2026, 4, 20), LocalDate.of(2026, 4, 23)))
                .isEqualByComparingTo(BigDecimal.valueOf(15));

        assertThat(loanService.calculateFine(LocalDate.of(2026, 4, 20), LocalDate.of(2026, 4, 20)))
                .isEqualByComparingTo(BigDecimal.ZERO);
    }
}
