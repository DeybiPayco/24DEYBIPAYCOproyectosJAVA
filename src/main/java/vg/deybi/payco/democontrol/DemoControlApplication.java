package vg.deybi.payco.democontrol;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;
import java.util.ResourceBundle;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoControlApplication {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaBienvenida ventana = new VentanaBienvenida();

            // Lógica para el botón en español (ya existente)
            ventana.addBotonEsListener(e -> {
                Locale locale = Locale.getDefault();
                ResourceBundle mensajes = ResourceBundle.getBundle("messages", locale);

                String nombre = JOptionPane.showInputDialog(
                        ventana,
                        mensajes.getString("prompt_nombre"),
                        mensajes.getString("titulo_input"),
                        JOptionPane.QUESTION_MESSAGE
                );

                if (nombre != null && !nombre.trim().isEmpty()) {
                    String saludo = String.format(mensajes.getString("saludo_personalizado"), nombre);
                    JOptionPane.showMessageDialog(ventana, saludo, mensajes.getString("titulo_saludo"), JOptionPane.INFORMATION_MESSAGE);
                } else if (nombre != null) {
                    JOptionPane.showMessageDialog(ventana, mensajes.getString("error_nombre_vacio"), mensajes.getString("titulo_error"), JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(ventana, mensajes.getString("cancelado"), mensajes.getString("titulo_aviso"), JOptionPane.WARNING_MESSAGE);
                }
            });

            // Lógica para el nuevo botón en inglés
            ventana.addBotonEnListener(e -> {
                Locale locale = Locale.US; // Fija el idioma a inglés
                ResourceBundle mensajes = ResourceBundle.getBundle("messages", locale);

                String nombre = JOptionPane.showInputDialog(
                        ventana,
                        mensajes.getString("prompt_nombre"),
                        mensajes.getString("titulo_input"),
                        JOptionPane.QUESTION_MESSAGE
                );

                if (nombre != null && !nombre.trim().isEmpty()) {
                    String saludo = String.format(mensajes.getString("saludo_personalizado"), nombre);
                    JOptionPane.showMessageDialog(ventana, saludo, mensajes.getString("titulo_saludo"), JOptionPane.INFORMATION_MESSAGE);
                } else if (nombre != null) {
                    JOptionPane.showMessageDialog(ventana, mensajes.getString("error_nombre_vacio"), mensajes.getString("titulo_error"), JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(ventana, mensajes.getString("cancelado"), mensajes.getString("titulo_aviso"), JOptionPane.WARNING_MESSAGE);
                }
            });

            ventana.setVisible(true);
        });
    }
}