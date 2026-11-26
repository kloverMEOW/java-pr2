package ua.dut.finance.source;

import java.io.IOException;
import java.util.List;

// джерело даних: звідки взяти рядки, неважливо файл це чи url
public interface DataSource {
    List<String> readLines() throws IOException;
}
