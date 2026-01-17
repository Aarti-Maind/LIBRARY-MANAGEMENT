package com.app.lm.service;

import com.app.lm.Enums.Status;
import com.app.lm.model.*;
import com.app.lm.repository.*;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class IssueServiceImpl implements IssueService {

    private final IssueRepository issueRepository;
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;

    public IssueServiceImpl(IssueRepository issueRepository,
                            StudentRepository studentRepository,
                            BookRepository bookRepository) {
        this.issueRepository = issueRepository;
        this.studentRepository = studentRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public Issue issueBook(int studentId, int bookId) {

        Student student = studentRepository.findById(studentId).orElseThrow();
        Book book = bookRepository.findById(bookId).orElseThrow();

        if (!book.isAvailable()) {
            throw new RuntimeException("Book already issued");
        }

        Issue issue = new Issue();
        issue.setStudent(student);
        issue.setBook(book);
        issue.setReturned(false);

        book.setAvailable(false);
        student.getCard().setStatus(Status.BLOCKED);

        bookRepository.save(book);
        issueRepository.save(issue);

        return issue;
    }

    @Override
    public Issue returnBook(int issueId) {

        Issue issue = issueRepository.findById(issueId).orElseThrow();

        issue.setReturned(true);
        issue.setReturnDate(new Date());

        Book book = issue.getBook();
        book.setAvailable(true);

        Student student = issue.getStudent();
        student.getCard().setStatus(Status.ACTIVE);

        bookRepository.save(book);
        return issueRepository.save(issue);
    }
}
