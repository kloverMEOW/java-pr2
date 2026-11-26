package ua.dut.finance;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class TransactionReportGenerator {

    public static void printBalanceReport(double totalBalance) {
        System.out.println("Загальний баланс: " + totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.println(expense.getDate() + " " + expense.getDescription() + ": " + expense.getAmount());
        }
    }

    public static void printPeriodReport(String period, Optional<Transaction> max, Optional<Transaction> min) {
        System.out.println("Витрати за період " + period + ":");
        System.out.println("  найбільша: " + max.map(TransactionReportGenerator::shortInfo).orElse("немає"));
        System.out.println("  найменша:  " + min.map(TransactionReportGenerator::shortInfo).orElse("немає"));
    }

    private static String shortInfo(Transaction t) {
        return t.getDate() + " " + t.getDescription() + " " + t.getAmount();
    }

    // один символ * це 1000 грн
    public static void printChart(String title, Map<String, Double> data) {
        System.out.println(title + " (* = 1000 грн):");
        // ширина колонки під найдовший рядок зірочок
        int width = 1;
        for (double v : data.values()) {
            width = Math.max(width, (int) Math.round(v / 1000));
        }
        for (Map.Entry<String, Double> e : data.entrySet()) {
            int stars = (int) Math.round(e.getValue() / 1000);
            System.out.printf("%-20s %-" + width + "s %8.0f%n", e.getKey(), "*".repeat(stars), e.getValue());
        }
    }
}
