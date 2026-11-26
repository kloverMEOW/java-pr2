package ua.dut.finance;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

class TransactionAnalyzerTest {

    @Test
    void testCalculateTotalBalance() {
        Transaction transaction1 = new Transaction("01-01-2023", 100.0, "Дохід");
        Transaction transaction2 = new Transaction("02-01-2023", -50.0, "Витрата");
        Transaction transaction3 = new Transaction("03-01-2023", 150.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(transaction1, transaction2, transaction3);

        double result = TransactionAnalyzer.calculateTotalBalance(transactions);

        Assertions.assertEquals(200.0, result, "Розрахунок загального балансу неправильний");
    }

    @Test
    void testCountTransactionsByMonth() {
        Transaction transaction1 = new Transaction("01-02-2023", 50.0, "Дохід");
        Transaction transaction2 = new Transaction("15-02-2023", -20.0, "Витрата");
        Transaction transaction3 = new Transaction("05-03-2023", 100.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(transaction1, transaction2, transaction3);

        int countFeb = TransactionAnalyzer.countTransactionsByMonth(transactions, "02-2023");
        int countMar = TransactionAnalyzer.countTransactionsByMonth(transactions, "03-2023");

        Assertions.assertEquals(2, countFeb, "Кількість транзакцій за лютий неправильна");
        Assertions.assertEquals(1, countMar, "Кількість транзакцій за березень неправильна");
    }

    @Test
    void testFindTopExpenses() {
        List<Transaction> transactions = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            transactions.add(new Transaction("01-01-2024", -i * 100.0, "Витрата " + i));
        }
        transactions.add(new Transaction("02-01-2024", 5000.0, "Зарплата"));

        List<Transaction> top = TransactionAnalyzer.findTopExpenses(transactions);

        Assertions.assertEquals(10, top.size(), "Має бути рівно 10 витрат");
        Assertions.assertEquals(-1500.0, top.get(0).getAmount(), "Першою має бути найбільша витрата");
        Assertions.assertEquals(-600.0, top.get(9).getAmount());
        Assertions.assertTrue(top.stream().allMatch(t -> t.getAmount() < 0), "Доходів у списку бути не повинно");
    }

    @Test
    void testMaxAndMinExpenseInPeriod() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("05-12-2023", -7850, "Сільпо"),
                new Transaction("18-12-2023", -600, "Кав'ярня"),
                new Transaction("10-12-2023", 80000, "Зарплата"),
                new Transaction("05-01-2024", -9000, "Сільпо"));
        LocalDate from = LocalDate.of(2023, 12, 1);
        LocalDate to = LocalDate.of(2023, 12, 31);

        Assertions.assertEquals(-7850, TransactionAnalyzer.findMaxExpense(transactions, from, to).get().getAmount());
        Assertions.assertEquals(-600, TransactionAnalyzer.findMinExpense(transactions, from, to).get().getAmount());
    }

    @Test
    void testExpensesByCategory() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("05-12-2023", -1000, "Аптека"),
                new Transaction("06-12-2023", -500, "Аптека"),
                new Transaction("07-12-2023", -3000, "Бензин"),
                new Transaction("08-12-2023", 2000, "Премія"));

        Map<String, Double> map = TransactionAnalyzer.expensesByCategory(transactions);

        Assertions.assertEquals(2, map.size());
        Assertions.assertEquals(1500.0, map.get("Аптека"));
        Assertions.assertEquals("Бензин", map.keySet().iterator().next(), "Першою має йти найбільша категорія");
    }
}
