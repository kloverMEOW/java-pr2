package ua.dut.finance;

import java.util.ArrayList;
import java.util.List;

// обробка рядків окремо від читання
public abstract class TransactionParser {

    public static Transaction parseLine(String line) {
        String[] values = line.split(",");
        return new Transaction(values[0].trim(), Double.parseDouble(values[1].trim()), values[2].trim());
    }

    public static List<Transaction> parse(List<String> lines) {
        List<Transaction> result = new ArrayList<>();
        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }
            result.add(parseLine(line));
        }
        return result;
    }
}
