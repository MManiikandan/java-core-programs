package oops;

public class Account {
    static String bankName;
    static String bankIFSCcode;
    String accountName;
    long accountNumber;
    double balance;
    float interestRate;
    static{
        System.out.println("Static block");
        bankName="IOB Bank";
        bankIFSCcode="IOB123";
    }
    {
       System.out.println("Instance block");
       interestRate=7.5F;
    }
    public Account(){
        System.out.println("Default Constructor for Account");
    }
    public Account( String accountName
            , long accountNumber, double balance) {
        this();
        System.out.println("Object is Initializing");
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void printAccountDetails(){
        System.out.println("non- method for Account");
        System.out.println("Account Name: " + accountName);
        System.out.println("Account Number: " + accountNumber);
    }
    public static void printBank(){
       System.out.println("Static method for Account");
       System.out.println("Bank Name : "+bankName);
       System.out.println("IFSC Code : "+bankIFSCcode);
    }

}
