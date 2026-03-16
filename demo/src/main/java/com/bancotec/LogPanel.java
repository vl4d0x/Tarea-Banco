package com.bancotec;

import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Panel inferior de la ventana.
 * Muestra los mensajes de log dentro de un área de texto con scroll vertical.
 * Los mensajes nuevos se agregan al final y el scroll baja automáticamente.
 */
public class LogPanel extends JPanel {

    private JTextArea   areaLogs;       // Área donde se imprimen los mensajes
    private JScrollPane scrollPane;     // Scroll que envuelve el área de texto

    // Formato de hora para prefijarlo en cada mensaje: HH:mm:ss
    private static final DateTimeFormatter FORMATO_HORA =
            DateTimeFormatter.ofPattern("HH:mm:ss"); // <-- CAMBIA el formato si lo deseas

    public LogPanel() {
        inicializarPanel();
        inicializarComponentes();
        ensamblarPanel();
    }

    // ─── Estilo del panel ──────────────────────────────────────────────────────
    private void inicializarPanel() {
        // BorderLayout para que el scroll ocupe todo el espacio disponible
        setLayout(new BorderLayout());

        // ── Color de fondo del panel de logs ─────────────────────────────────
        setBackground(new Color(30, 30, 30));   // <-- CAMBIA AQUÍ el color de fondo

        // ── Altura fija del panel de logs ────────────────────────────────────
        setPreferredSize(new Dimension(0, 180)); // <-- CAMBIA AQUÍ la altura (en píxeles)

        // ── Título/borde del recuadro de logs ────────────────────────────────
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100)),
                "Logs",                       // <-- CAMBIA AQUÍ el título del recuadro
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 12),
                Color.LIGHT_GRAY             // <-- CAMBIA AQUÍ el color del título
        ));
    }

    // ─── Creación del JTextArea y el JScrollPane ──────────────────────────────
    private void inicializarComponentes() {

        // ── Configuración del área de texto ───────────────────────────────────
        areaLogs = new JTextArea();
        areaLogs.setEditable(false);           // El usuario no puede editar los logs
        areaLogs.setLineWrap(true);            // Ajuste automático de líneas largas
        areaLogs.setWrapStyleWord(true);

        // ── Fuente del área de logs ───────────────────────────────────────────
        areaLogs.setFont(new Font("Monospaced", Font.PLAIN, 12)); // <-- CAMBIA fuente/tamaño

        // ── Colores del área de texto ─────────────────────────────────────────
        areaLogs.setBackground(new Color(20, 20, 20));  // <-- CAMBIA color de fondo del texto
        areaLogs.setForeground(new Color(180, 255, 180)); // <-- CAMBIA color del texto (verde terminal)
        areaLogs.setCaretColor(Color.WHITE);

        // ── Margen interno del área de texto ─────────────────────────────────
        areaLogs.setMargin(new Insets(5, 8, 5, 8));

        // ── ScrollPane: solo scroll vertical; horizontal desactivado ──────────
        scrollPane = new JScrollPane(areaLogs);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(null); // Sin doble borde (el del panel ya lo tiene)
    }

    // ─── Agregar el scroll al panel ───────────────────────────────────────────
    private void ensamblarPanel() {
        add(scrollPane, BorderLayout.CENTER);
    }

    // ─── Método público para escribir un mensaje en el log ────────────────────
    /**
     * Agrega una línea al área de logs con la hora actual como prefijo.
     * Ejemplo de uso: logPanel.agregarLog("[INFO] Transacción procesada.");
     *
     * @param mensaje Texto del mensaje a registrar
     */
    public void agregarLog(String mensaje) {
        // ── Prefijo de hora (elimina la variable 'hora' si no quieres timestamp) ──
        String hora = LocalTime.now().format(FORMATO_HORA); // <-- QUITA esto si no quieres hora

        // Agrega la línea al área de texto
        areaLogs.append("[" + hora + "] " + mensaje + "\n"); // <-- AJUSTA el formato del mensaje

        // Hace scroll automático hasta el último mensaje
        areaLogs.setCaretPosition(areaLogs.getDocument().getLength());
    }

    /**
     * Borra todos los mensajes del área de logs.
     * Ejemplo de uso: logPanel.limpiarLogs();
     */
    public void limpiarLogs() {
        areaLogs.setText(""); // <-- LLAMA ESTE MÉTODO para limpiar el log
    }
}
