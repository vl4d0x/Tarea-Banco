package com.bancotec;

import java.util.concurrent.atomic.AtomicBoolean;

public class Main {

    public static void main(String[] args) {
        BankAccount cuentaBanco = new BankAccount();

        // Variables para los hilos
        ATMThread atm1;
        ATMThread atm2;

        // Creamos flag
        AtomicBoolean condicionDeCarrera = new AtomicBoolean();
        condicionDeCarrera.set(false);

        int intentos = 1;
        do {
            System.out.println("**** Intento " + intentos++ + "****");

            cuentaBanco.setBalance(1000);

            // Asignamos nuevas instancias a los hilos
            atm1 = new ATMThread(cuentaBanco, "ATM 1");
            atm2 = new ATMThread(cuentaBanco, "ATM 2");

            atm1.start();
            atm2.start();

            // Nuestro hilo main espera a que terminen los hilos atm
            try {
                atm1.join();
                atm2.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        } while (cuentaBanco.getBalance() >= 0 && intentos < 100);
    }
}