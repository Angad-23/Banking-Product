package Service.impl;

import Service.BankService;
import domain.Account;
import domain.Transaction;
import domain.Type;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import repository.AccountRepository;
import repository.TransactionRepository;

public class BankServiceImpl implements  BankService {
    
    private final AccountRepository accountRepository=new AccountRepository();
    private final TransactionRepository transactionRepository=new TransactionRepository();

    @Override
    public String openAccount(String name, String email, String accountType) {

        String customerID = UUID.randomUUID().toString();
        
        int temp = accountRepository.findAll().size()+1;
        String accountNumber = getAccountNumber();
        Account acc=new Account(accountNumber, customerID, 0, accountType);
        
        accountRepository.save(acc);
        
        return accountNumber;
    }
    
    private String getAccountNumber(){
        int size = accountRepository.findAll().size() + 1;
        return String.format("AC%06d", size);
    }

    @Override
    public List<Account> listAccounts() {
        return accountRepository.findAll().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    @Override
    public void deposit(String accountNumber, Double amount, String note) {
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account Not Found: " + accountNumber));
        account.setBalance(account.getBalance() + amount);
        
        //String accountNumber, String id, Type type, Double amount, LocalDateTime timestamp, String note
        Transaction transaction = new Transaction(account.getAccountNumber() , 
                UUID.randomUUID().toString(), Type.DEPOSIT, amount, LocalDateTime.now(), note);
    }

    @Override
    public void deposit() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static class transactionRepository {

        public transactionRepository() {
        }
    }
    
    
    
}
