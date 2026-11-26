package ua.dut.finance;

import java.util.List;

// задача 1: просто прочитати файл і вивести вміст
public class PrintAll {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";
        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }
}
