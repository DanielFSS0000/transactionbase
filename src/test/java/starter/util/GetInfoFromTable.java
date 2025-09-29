package starter.util;

import io.cucumber.datatable.DataTable;
import starter.models.LoginModel;
import starter.models.TransactionModel;

import java.util.List;

public class GetInfoFromTable {

    //Recibe DataTable
    public static LoginModel getLoginCredentials(DataTable userLogin){

        List<List<String>> rows = userLogin.asLists(String.class);
        String userName = "";
        String password = "";
        for(List<String> columns: rows){
            userName = columns.get(0);
            password = columns.get(1);
        }
        //
        LoginModel loginModel = new LoginModel();
        loginModel.setUserName(userName);
        loginModel.setPassword(password);

        return loginModel;
    }
    public static TransactionModel getTransactionInfo(DataTable transactionInfo){

        List<List<String>> rows = transactionInfo.asLists(String.class);
        String transactionDate = "";
        String transactionAmount = "";
        String transactionDescription ="";
        for(List<String> columns: rows) {
            transactionDate = columns.get(0);
            transactionAmount = columns.get(1);
            transactionDescription = columns.get(2);
        }
        //
        TransactionModel transactionModel = new TransactionModel();
        transactionModel.setTransactionDate(transactionDate);
        transactionModel.setTransactionAmount(transactionAmount);
        transactionModel.setTransactionDescription(transactionDescription);


        return transactionModel;
    }

}
