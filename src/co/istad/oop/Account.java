package co.istad.oop;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Account {
    private String actNo;
    private String actName;
    private BigDecimal balance;
    private LocalDate createdAt;

    public String getActNo(){
        return actNo;
    }

    public void setActNo(String actNo) {
        this.actNo = actNo;
    }

    public String getActName(){
        return actName;
    }

    public void setActName(String actName) {
        this.actName = actName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public LocalDate getCreatedAt(){
        return createdAt;
    }

    public void setCreateAt(LocalDate createdAt){
        this.createdAt = createdAt;
    }

    public Account(String actNo, String actName, BigDecimal balance, LocalDate createdAt) {
        this.actNo = actNo;
        this.actName = actName;
        this.balance = balance;
        this.createdAt = createdAt;
    }
    public Account() {};

    public void deposit(BigDecimal amount){
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            System.out.println("Invalid amount..!");
            return;
        }
        balance = balance.add(amount);
    }

    public void withdrawal (BigDecimal amount){
        if (amount.compareTo(BigDecimal.ONE)<=0){
            System.out.println("Amount must be bigger than 0 ..!");
            return;
        }
        if(amount.compareTo(balance)>0){
            System.out.println("Insufficient balance..!");
            return;
        }
        balance = balance.subtract(amount) ;
    }

    public void checkBalance( ){
        System.out.println("Account no : "+actNo);
        System.out.println("Account name : "+actName);
        System.out.println("Account balance : "+balance);
        System.out.println("Account create at : "+ createdAt);
    }


}
