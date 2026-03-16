package com.bancotec;

import java.util.concurrent.Semaphore;

public class BankAccount {

    private int balance = 1000;

    public Semaphore semaphore;

    public BankAccount(){
        this.semaphore = new Semaphore(1);
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public String withdraw(int amount) {
        String log = "";

        String nombreHilo = "[" + Thread.currentThread().getName() + "] ";

        if (balance >= amount) {

            log += nombreHilo + "esta retirando " + amount;

            balance = balance - amount;

            log += nombreHilo + " Saldo restante:" + balance;

        } else
            log += nombreHilo + "Fondos insuficientes al intentar retirar " + amount;
           
        return log;
    }
}
