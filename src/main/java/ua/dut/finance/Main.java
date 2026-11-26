package ua.dut.finance;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : "https://informer.com.ua/dut/java/pr2.csv";
        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);
        System.out.println("Прочитано транзакцій: " + transactions.size());
        System.out.println();

        TransactionReportGenerator.printBalanceReport(TransactionAnalyzer.calculateTotalBalance(transactions));

        String monthYear = "01-2024";
        int count = TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear);
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear, count);
        System.out.println();

        TransactionReportGenerator.printTopExpensesReport(TransactionAnalyzer.findTopExpenses(transactions));
        System.out.println();

        LocalDate from = LocalDate.of(2023, 12, 1);
        LocalDate to = LocalDate.of(2023, 12, 31);
        TransactionReportGenerator.printPeriodReport("01-12-2023 .. 31-12-2023",
                TransactionAnalyzer.findMaxExpense(transactions, from, to),
                TransactionAnalyzer.findMinExpense(transactions, from, to));
        System.out.println();

        TransactionReportGenerator.printChart("Витрати по категоріях", TransactionAnalyzer.expensesByCategory(transactions));
        System.out.println();
        TransactionReportGenerator.printChart("Витрати по місяцях", TransactionAnalyzer.expensesByMonth(transactions));
    }
}
