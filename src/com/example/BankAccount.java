package com.example;
class BankAccount {
    private String accountNumber;
    private String AccountHolder;
    private double balance;

    public BankAccount(String accountNumber, String getAccountHolder) {
        this.accountNumber = accountNumber;
        this.AccountHolder = getAccountHolder;
    }

    public void depositMoney(double money){
        if(money <= 0){
            System.out.println("Invalid");
        }else {
            balance += money;
        }
    }
    public double withdrawMoney (double money){
        if(money <= 0){
            System.out.println("Invalid Withdraw");
        }else if( balance >= money){
            balance -= money;
        }else{
            money = balance;
            balance = 0;
        }
        return money;
    }
}
