package vg.deybi.payco.democontrol;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Locale;
import java.util.ResourceBundle;

public class VentanaBienvenida extends JFrame {

    private JButton botonSaludoEs;
    private JButton botonSaludoEn; // Nuevo botón

    public VentanaBienvenida() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Bienvenid@");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250); // Aumenta el tamaño para que quepan los dos botones
        setLocationRelativeTo(null);

        try {
            setIconImage(new ImageIcon(getClass().getResource("/icon.png")).getImage());
        } catch (Exception e) {
            System.err.println("No se pudo cargar el icono.");
        }

        JPanel panel = new JPanel();
        panel.setBackground(new Color(220, 230, 241));
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20)); // Centra los botones

        // Botón para el saludo en español
        botonSaludoEs = new JButton("Mostrar saludo");
        botonSaludoEs.setFont(new Font("Arial", Font.BOLD, 14));
        botonSaludoEs.setBackground(new Color(79, 112, 156));
        botonSaludoEs.setForeground(Color.red);
        panel.add(botonSaludoEs);

        // Nuevo botón para el saludo en inglés
        botonSaludoEn = new JButton("Show greeting");
        botonSaludoEn.setFont(new Font("Arial", Font.BOLD, 14));
        botonSaludoEn.setBackground(new Color(112, 146, 190)); // Color ligeramente diferente
        botonSaludoEn.setForeground(Color.black);
        panel.add(botonSaludoEn);

        add(panel);
    }

    public void addBotonEsListener(ActionListener listener) {
        botonSaludoEs.addActionListener(listener);
    }

    public void addBotonEnListener(ActionListener listener) { // Nuevo método para el segundo botón
        botonSaludoEn.addActionListener(listener);
    }
}