package com.example;

public class TestBankAccount {
    public static void main (String[] args){
        BankAccount account = new BankAccount("001", "Rahul");
        account.depositMoney(1000);
        System.out.println(account.withdrawMoney(200));
        account.withdrawMoney(500);
        account.depositMoney(0);
        account.depositMoney(-34);
        account.withdrawMoney(1000);
        account.withdrawMoney(-45);

    }
}
