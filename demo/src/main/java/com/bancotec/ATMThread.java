package com.bancotec;

import java.util.Random;

public class ATMThread extends Thread {

    private BankAccount account;

    public ATMThread(BankAccount account, String name) {
        super(name);
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 3; i++) {
            Random random = new Random();
            try {
                sleep(random.nextInt(0, 8));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            account.withdraw(random.nextInt(100, 300));
        }
    }
}
