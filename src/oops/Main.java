package oops;

import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Account accObj=new Account(
           "Kishore",
                351234,
                50000.00
        );
        Account aaccObj2=new Account(
                "Rahul",
                351235,
                500000.00
        );
         accObj.printAccountDetails();
         Account.printBank();

    }
}
