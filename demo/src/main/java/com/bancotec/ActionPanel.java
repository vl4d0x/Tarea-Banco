package com.bancotec;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Panel central de la ventana.
 * Contiene el botón principal que dispara la lógica de negocio.
 */
public class ActionPanel extends JPanel {

    private JButton botonSimular; // Botón que inicia la simulación
    private LogPanel logPanel; // Referencia al panel de logs para escribir mensajes
    private HeaderPanel headerPanel;
    private BankAccount cuentaBanco;

    // Constructor inicial (logPanel se puede asignar después con setLogPanel)
    public ActionPanel(LogPanel logPanel,HeaderPanel headerPanel, BankAccount cuentaBanco) {
        this.logPanel = logPanel;
        this.cuentaBanco = cuentaBanco;
        this.headerPanel = headerPanel;
        inicializarPanel();
        inicializarComponentes();
        ensamblarPanel();
    }

    // ─── Estilo del panel ──────────────────────────────────────────────────────
    private void inicializarPanel() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 0, 20)); // Centrado, con margen vertical

        // ── Color de fondo del panel central ─────────────────────────────────
        setBackground(new Color(60, 60, 60)); // <-- CAMBIA AQUÍ el color de fondo
    }

    // ─── Creación del botón ───────────────────────────────────────────────────
    private void inicializarComponentes() {

        // ── Texto del botón ───────────────────────────────────────────────────
        botonSimular = new JButton("Simular Transacciones"); // <-- CAMBIA AQUÍ el texto del botón

        // ── Tamaño del botón (ancho x alto) ───────────────────────────────────
        botonSimular.setPreferredSize(new Dimension(220, 45)); // <-- CAMBIA AQUÍ el tamaño

        // ── Fuente del botón ──────────────────────────────────────────────────
        botonSimular.setFont(new Font("SansSerif", Font.BOLD, 14)); // <-- CAMBIA fuente/tamaño

        // ── Colores del botón ─────────────────────────────────────────────────
        botonSimular.setBackground(new Color(70, 130, 180)); // <-- CAMBIA color de fondo del botón
        botonSimular.setForeground(Color.WHITE); // <-- CAMBIA color del texto del botón
        botonSimular.setFocusPainted(false); // Quita el borde de foco predeterminado
        botonSimular.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // ── Acción al hacer clic en el botón ──────────────────────────────────
        botonSimular.addActionListener((ActionEvent e) -> alClickarSimular());
    }

    // ─── Agregar componentes al panel ─────────────────────────────────────────
    private void ensamblarPanel() {
        add(botonSimular);
    }

    // ─── Lógica que se ejecuta al hacer clic en "Simular Transacciones" ───────
    private void alClickarSimular() {

        // Recibe un integer y tambien lo devuelve
        new SwingWorker<Integer, String>() {

            @Override
            protected Integer doInBackground() throws Exception {
                // ─── Corre en un hilo separado (NO el EDT) ───────────────────
                // Aquí va todo el trabajo pesado.
                // NUNCA toques componentes Swing aquí.

                // Variables para los hilos
                ATMThread atm1;
                ATMThread atm2;

                // Creamos flag
                AtomicBoolean condicionDeCarrera = new AtomicBoolean();
                condicionDeCarrera.set(false);

                int intentos = 1;
                do {
                    publish("**** Intento " + intentos++ + "****");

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

                        // Una vez que terminan
                        publish(atm1.getLog());
                        publish(atm2.getLog());

                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                } while (cuentaBanco.getBalance() >= 0 && intentos <= 100);

                if (cuentaBanco.getBalance() < 0) {
                    publish("[+] CONDICION DE CARRERA EXPLOTADA [+]");
                    publish("Balance final = " + cuentaBanco.getBalance());
                    publish("Total de intentos = " + intentos);
                } else
                    publish("[-] CONDICION DE CARRERA NO EXPLOTADA [-]");

                return cuentaBanco.getBalance(); // Este valor llega a done()
            }

            protected void process(List<String> chunks) {
                for (String m : chunks) {
                    logPanel.agregarLog(m);
                }

            }

            @Override
            protected void done(){
                try {
                    headerPanel.setBalance(get());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (ExecutionException e) {
                    e.printStackTrace();
                }
            }

        }.execute();
    }

    // ─── Setter para asignar el LogPanel después de la construcción ───────────
    public void setLogPanel(LogPanel logPanel) {
        this.logPanel = logPanel;
    }
}
