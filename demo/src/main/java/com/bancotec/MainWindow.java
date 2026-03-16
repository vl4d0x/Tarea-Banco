package com.bancotec;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal de la aplicación.
 * Configura el JFrame base y organiza los paneles internos.
 */
public class MainWindow extends JFrame {

    // ─── Paneles que componen la ventana ───────────────────────────────────────
    private HeaderPanel  headerPanel;   // Parte superior: título y balance
    private ActionPanel  actionPanel;   // Parte media: botón de acción
    private LogPanel     logPanel;      // Parte inferior: área de logs con scroll

    public MainWindow() {
        inicializarVentana();
        inicializarComponentes();
        ensamblarVentana();
    }

    // ─── Configuración general del JFrame ─────────────────────────────────────
    private void inicializarVentana() {
        // ── Título que aparece en la barra de la ventana ──────────────────────
        setTitle("Mi Aplicación");                          // <-- CAMBIA AQUÍ el título de la barra

        // ── Tamaño inicial de la ventana (ancho x alto en píxeles) ────────────
        setSize(600, 500);                                  // <-- CAMBIA AQUÍ el tamaño

        // ── Posición: null centra la ventana en la pantalla ───────────────────
        setLocationRelativeTo(null);

        // ── Cierra el proceso al cerrar la ventana ────────────────────────────
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ── Impide que el usuario redimensione la ventana ─────────────────────
        setResizable(false);                                // <-- CAMBIA A true si quieres que sea redimensionable

        // ── Layout principal: columna única, los paneles se apilan verticalmente
        setLayout(new BorderLayout(10, 10));

        // ── Margen interior de la ventana (arriba, izquierda, abajo, derecha) ─
        getRootPane().setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    // ─── Creación de los paneles internos ─────────────────────────────────────
    private void inicializarComponentes() {
        headerPanel = new HeaderPanel();
        actionPanel = new ActionPanel(logPanel, headerPanel, new BankAccount());  // logPanel aún es null aquí; se conecta abajo
        logPanel    = new LogPanel();

        // Conecta el botón con el panel de logs una vez que ambos existen
        actionPanel.setLogPanel(logPanel);
    }

    // ─── Colocación de paneles dentro del BorderLayout ────────────────────────
    private void ensamblarVentana() {
        add(headerPanel, BorderLayout.NORTH);   // Título + balance → parte superior
        add(actionPanel, BorderLayout.CENTER);  // Botón             → centro
        add(logPanel,    BorderLayout.SOUTH);   // Logs + scroll     → parte inferior
    }
}
