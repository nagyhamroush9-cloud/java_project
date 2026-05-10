package com.inventory.dao;

import com.inventory.model.Transaction;
import com.inventory.data.DataStore;
import java.util.List;
import java.util.ArrayList;

public class TransactionDAO {

    public void addTransaction(Transaction transaction) {
        DataStore.transactions.add(transaction);
        System.out.println("Transaction recorded successfully.");
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(DataStore.transactions);
    }

    public List<Transaction> getTransactionsByProduct(int productId) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction t : DataStore.transactions) {
            if (t.getProductId() == productId) {
                result.add(t);
            }
        }
        return result;
    }
}