package com.example.library;

import com.example.library.book.Book;
import com.example.library.book.BookRepository;
import com.example.library.member.Member;
import com.example.library.member.MemberRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public DataSeeder(BookRepository bookRepository, MemberRepository memberRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    @Override
    public void run(String... args) {
        if (bookRepository.count() == 0) {
            bookRepository.save(new Book("Clean Code", "Robert C. Martin", "Programming", "9780132350884", 2008));
            bookRepository.save(new Book("Effective Java", "Joshua Bloch", "Programming", "9780134685991", 2018));
            bookRepository.save(new Book("Atomic Habits", "James Clear", "Self Help", "9780735211292", 2018));
        }

        if (memberRepository.count() == 0) {
            memberRepository.save(new Member("Aisha Khan", "aisha@example.com", "9876543210"));
            memberRepository.save(new Member("Rahul Nair", "rahul@example.com", "9876501234"));
        }
    }
}
