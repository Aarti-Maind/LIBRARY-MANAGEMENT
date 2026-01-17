package com.app.lm.service;

import com.app.lm.model.Issue;

public interface IssueService {

    Issue issueBook(int studentId, int bookId);
    Issue returnBook(int issueId);
}
