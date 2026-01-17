package com.app.lm.service;

import com.app.lm.model.Transaction;
import com.app.lm.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Transaction createTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    @Override
    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Transaction not found with id: " + id));
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @Override
    public Transaction updateTransaction(Long id, Transaction transaction) {

        Transaction existing = getTransactionById(id);

        existing.setStudentId(transaction.getStudentId());
        existing.setBookId(transaction.getBookId());
        existing.setIssueDate(transaction.getIssueDate());
        existing.setReturnDate(transaction.getReturnDate());
        existing.setStatus(transaction.getStatus());
        existing.setFineAmount(transaction.getFineAmount());

        return transactionRepository.save(existing);
    }

    @Override
    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }
}
