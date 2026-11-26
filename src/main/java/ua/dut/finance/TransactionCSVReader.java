package ua.dut.finance;

import ua.dut.finance.source.DataSource;
import ua.dut.finance.source.FileDataSource;
import ua.dut.finance.source.UrlDataSource;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {

    // якщо шлях починається з http то читаємо з мережі, інакше з диска
    public static List<Transaction> readTransactions(String filePath) {
        DataSource source = filePath.startsWith("http")
                ? new UrlDataSource(filePath)
                : new FileDataSource(Path.of(filePath));
        return readTransactions(source);
    }

    public static List<Transaction> readTransactions(DataSource source) {
        try {
            return TransactionParser.parse(source.readLines());
        } catch (IOException e) {
            System.out.println("Не вдалося прочитати дані: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
