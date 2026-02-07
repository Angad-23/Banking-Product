package app;

//import Service.BankService;
import Service.BankService;
import Service.impl.BankServiceImpl;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        BankService bankService=new BankServiceImpl();
        
        System.out.println("Welcome TO COnsole Bank");
        
        boolean run=true;
        while(run){
            System.out.println("""
                           1. Open Account
                           2. Deposit
                           3. Withdraw
                           4. Transfer
                           5. Account Statement
                           6. Lists Accounts
                           7. Search Accounts by Customer Name
                           0. Exit
                           """);
        System.out.print("Choose: ");
        String choice = sc.nextLine().trim();
        System.out.println("Choice: " + choice);
        
        switch(choice){
            case "1" -> openAccount(sc, bankService);
            case "2" -> deposit(sc, bankService);
            case "3" -> withdraw(sc);
            case "4" -> transfer(sc);
            case "5" -> statement(sc);
            case "6" -> listAccount(sc, bankService);
            case "7" -> searchAccount(sc);
            case "0" -> run = false;   
        }
        }
        
    }

    private static void openAccount(Scanner sc, BankService bankService) {
        System.out.println("Customer name: ");
        String name = sc.nextLine().trim();
        System.out.println("Customer Email: ");
        String email = sc.nextLine().trim();
        System.out.println("Account Type (Saving/Current): ");
        String type = sc.nextLine().trim();
        System.out.println("Initial Deposit (Optional or blank for 0): ");
        String amountStr = sc.nextLine().trim();
        Double initial = Double.valueOf(amountStr);      //wrapper class
        
        String accountNumber = bankService.openAccount(name, email, type);
        if (initial>0) {
            bankService.deposit();
            System.out.println("");
        }
        bankService.openAccount(name, email, type);
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss a");
        System.out.println("Account successfully opened for "+ name + " on " + now.format(formatter));
    }

    private static void deposit(Scanner sc, BankService bankService) {
        
        System.out.println("Account Number: ");
        String accountNumber = sc.nextLine().trim();
        System.out.println("Amount: ");
        Double amount = Double.valueOf(sc.nextLine().trim());
        bankService.deposit(accountNumber, amount, "Deposit");
        System.out.println("Deposited: ");
    }

    private static void withdraw(Scanner sc) {
    }

    private static void transfer(Scanner sc) {
    }

    private static void statement(Scanner sc) {
    }

    private static void listAccount(Scanner sc, BankService bankService) 
    {
        bankService.listAccounts().forEach(a -> { 
            System.out.println(a.getAccountNumber() + " | " + a.getAccountType() + " | " + a.getBalance());
    });
    }

    private static void searchAccount(Scanner sc) {
    }
}
