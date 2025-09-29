package starter.models;


import lombok.Data;

@Data

public class TransactionModel {
    private String transactionDate;
    private String transactionAmount;
    private String transactionDescription;
}
