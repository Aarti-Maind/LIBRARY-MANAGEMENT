package com.app.lm.controller;

import com.app.lm.model.Issue;
import com.app.lm.service.IssueService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/issue")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping
    public Issue issueBook(@RequestParam int studentId,
                           @RequestParam int bookId) {
        return issueService.issueBook(studentId, bookId);
    }

    @PutMapping("/return/{issueId}")
    public Issue returnBook(@PathVariable int issueId) {
        return issueService.returnBook(issueId);
    }
}
