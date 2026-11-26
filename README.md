# ПР2 Фінансовий аналізатор

Читає транзакції з CSV (https://informer.com.ua/dut/java/pr2.csv), рахує баланс, кількість транзакцій за місяць,
10 найбільших витрат, найбільшу і найменшу витрату за період, будує текстові графіки витрат по категоріях і місяцях.

Читання розділене на джерело даних (`DataSource`: url або файл) і парсер (`TransactionParser`).
`TransactionCSVReader`, `TransactionAnalyzer`, `TransactionReportGenerator` зроблені абстрактними класами зі статичними методами.

```
mvn test
mvn compile
java -cp target/classes ua.dut.finance.Main
```
