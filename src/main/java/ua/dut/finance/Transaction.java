package ua.dut.finance;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    private String date;        // dd-MM-yyyy
    private double amount;      // мінус це витрата
    private String description; // використовую як категорію
}
