package com.example.library;

import java.time.LocalDate;

import com.example.library.book.Book;
import com.example.library.book.BookService;
import com.example.library.member.Member;
import com.example.library.member.MemberService;
import com.example.library.loan.LoanService;

import jakarta.validation.Valid;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LibraryController {

    private final BookService bookService;
    private final MemberService memberService;
    private final LoanService loanService;

    public LibraryController(BookService bookService, MemberService memberService, LoanService loanService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.loanService = loanService;
    }

    @GetMapping("/")
    public String dashboard(
            @RequestParam(defaultValue = "") String bookQuery,
            @RequestParam(defaultValue = "ALL") String status,
            @RequestParam(defaultValue = "") String memberQuery,
            Model model) {
        model.addAttribute("books", bookService.findBooks(bookQuery, status));
        model.addAttribute("members", memberService.findMembers(memberQuery));
        model.addAttribute("availableBooks", bookService.findBooks("", "AVAILABLE"));
        model.addAttribute("allMembers", memberService.findAll());
        model.addAttribute("loans", loanService.findActiveLoans());
        model.addAttribute("bookForm", new Book("", "", "", "", LocalDate.now().getYear()));
        model.addAttribute("memberForm", new Member("", "", ""));
        model.addAttribute("bookQuery", bookQuery);
        model.addAttribute("memberQuery", memberQuery);
        model.addAttribute("status", status);
        model.addAttribute("totalBooks", bookService.countAll());
        model.addAttribute("availableCount", bookService.countAvailable());
        model.addAttribute("issuedCount", bookService.countIssued());
        model.addAttribute("memberCount", memberService.countAll());
        model.addAttribute("activeLoanCount", loanService.countActive());
        model.addAttribute("overdueLoanCount", loanService.countOverdue());
        return "index";
    }

    @PostMapping("/books")
    public String addBook(@Valid @ModelAttribute("bookForm") Book book, BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Please enter valid book details.");
            return "redirect:/#books";
        }

        try {
            bookService.save(book);
            redirectAttributes.addFlashAttribute("success", "Book added to catalog.");
        } catch (DataIntegrityViolationException ex) {
            redirectAttributes.addFlashAttribute("error", "A book with this ISBN already exists.");
        }
        return "redirect:/#books";
    }

    @PostMapping("/members")
    public String addMember(@Valid @ModelAttribute("memberForm") Member member, BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Please enter valid member details.");
            return "redirect:/#members";
        }

        try {
            memberService.save(member);
            redirectAttributes.addFlashAttribute("success", "Member added successfully.");
        } catch (DataIntegrityViolationException ex) {
            redirectAttributes.addFlashAttribute("error", "A member with this email already exists.");
        }
        return "redirect:/#members";
    }

    @PostMapping("/loans")
    public String issueBook(
            @RequestParam long bookId,
            @RequestParam long memberId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDate,
            RedirectAttributes redirectAttributes) {
        try {
            loanService.issueBook(bookId, memberId, dueDate);
            redirectAttributes.addFlashAttribute("success", "Book issued successfully.");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/#loans";
    }

    @PostMapping("/loans/return")
    public String returnBook(@RequestParam long loanId, RedirectAttributes redirectAttributes) {
        try {
            redirectAttributes.addFlashAttribute("success", "Book returned. Fine: Rs " + loanService.returnBook(loanId));
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/#loans";
    }
}
