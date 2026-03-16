package com.bancotec;

import javax.swing.*;
import java.awt.*;

/**
 * Panel superior de la ventana.
 * Muestra el título principal de la aplicación y el valor del balance actual.
 */
public class HeaderPanel extends JPanel {

    private JLabel labelTitulo;   // Etiqueta con el nombre/título de la app
    private JLabel labelBalance;  // Etiqueta que muestra el balance numérico

    public HeaderPanel() {
        inicializarPanel();
        inicializarComponentes();
        ensamblarPanel();
    }

    // ─── Estilo del panel ──────────────────────────────────────────────────────
    private void inicializarPanel() {
        setLayout(new GridLayout(2, 1, 0, 5)); // 2 filas, 1 columna, separación 5px

        // ── Color de fondo del encabezado ────────────────────────────────────
        setBackground(new Color(45, 45, 45));   // <-- CAMBIA AQUÍ el color de fondo (R, G, B)

        // ── Margen interno del panel ─────────────────────────────────────────
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    // ─── Creación de etiquetas ────────────────────────────────────────────────
    private void inicializarComponentes() {

        // ── Texto del título principal ────────────────────────────────────────
        labelTitulo = new JLabel("Banco ITTol");  // <-- CAMBIA AQUÍ el título
        labelTitulo.setFont(new Font("SansSerif", Font.BOLD, 22)); // <-- CAMBIA tamaño/fuente
        labelTitulo.setForeground(Color.WHITE);                    // <-- CAMBIA color del texto
        labelTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        // ── Valor inicial del balance ─────────────────────────────────────────
        // Para actualizar el balance desde otra clase: headerPanel.setBalance("$1,234.56")
        labelBalance = new JLabel("Balance: $0.00");               // <-- CAMBIA el texto/valor inicial
        labelBalance.setFont(new Font("SansSerif", Font.PLAIN, 16));
        labelBalance.setForeground(new Color(180, 255, 180));      // <-- CAMBIA color del balance
        labelBalance.setHorizontalAlignment(SwingConstants.CENTER);
    }

    // ─── Agregar componentes al panel ─────────────────────────────────────────
    private void ensamblarPanel() {
        add(labelTitulo);
        add(labelBalance);
    }

    // ─── Método público para actualizar el balance desde otras clases ─────────
    /**
     * Actualiza el texto del balance.
     * Ejemplo de uso: headerPanel.setBalance("$1,500.00");
     *
     * @param nuevoBalance Texto con el nuevo valor a mostrar
     */
    public void setBalance(int nuevoBalance) {
        // <-- LLAMA ESTE MÉTODO para refrescar el balance en pantalla
        if(nuevoBalance < 0 ){
            labelBalance.setForeground(Color.red);
        }

        labelBalance.setText("Balance: " + nuevoBalance);
    }
}
