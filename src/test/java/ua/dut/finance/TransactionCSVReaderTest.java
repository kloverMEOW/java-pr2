package ua.dut.finance;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ua.dut.finance.source.DataSource;
import ua.dut.finance.source.FileDataSource;

import java.nio.file.Path;
import java.util.List;

class TransactionCSVReaderTest {

    @Test
    void testReadFromFile() {
        List<Transaction> list = TransactionCSVReader.readTransactions("src/test/resources/test.csv");

        Assertions.assertEquals(3, list.size());
        Transaction first = list.get(0);
        Assertions.assertEquals("05-12-2023", first.getDate());
        Assertions.assertEquals(-7850.0, first.getAmount());
        Assertions.assertEquals("Сільпо", first.getDescription());
    }

    @Test
    void testReadFromCustomSource() {
        // джерело можна підмінити, парсер від цього не залежить
        DataSource fake = () -> List.of("10-12-2023,80000,Зарплата", "", "12-12-2023,-100,Кава");
        List<Transaction> list = TransactionCSVReader.readTransactions(fake);

        Assertions.assertEquals(2, list.size());
        Assertions.assertEquals(80000.0, list.get(0).getAmount());
    }

    @Test
    void testMissingFileGivesEmptyList() {
        List<Transaction> list = TransactionCSVReader.readTransactions(new FileDataSource(Path.of("nope.csv")));
        Assertions.assertTrue(list.isEmpty());
    }
}
