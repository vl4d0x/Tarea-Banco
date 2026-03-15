package com.bancotec;

public class BankAccount {

    private int balance = 1000;

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void withdraw(int amount) {
        String nombreHilo = "[" + Thread.currentThread().getName() + "] ";

        if (balance >= amount) {

            System.out.println(nombreHilo + "esta retirando: " + amount);

            balance = balance - amount;

            System.out.println(nombreHilo + "Saldo restante: " + balance);
        } else
            System.out.println(nombreHilo + "Fondos insuficientes al intentar retirar " + amount);

    }
}
