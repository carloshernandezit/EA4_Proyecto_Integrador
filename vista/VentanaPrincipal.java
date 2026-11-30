package vista;

import java.awt.BorderLayout;
import javax.swing.*;
import modelo.DescuentoPorMonto;
import modelo.ReglaDescuento;
import persistencia.BaseDatos;

public class VentanaPrincipal extends JFrame {

    private JTextField campoMonto = new JTextField(10);
    private JButton botonCalcular = new JButton("Calcular Descuento");
    private JTextArea areaResultado = new JTextArea(8, 30);
    private ReglaDescuento regla = new DescuentoPorMonto();

    public VentanaPrincipal() {
        setTitle("Cafetería - Calculadora de descuento");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Total de la compra:"));
        panel.add(campoMonto);
        panel.add(botonCalcular);

        areaResultado.setEditable(false);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        areaResultado.append(BaseDatos.probarConexion() + "\n");

        botonCalcular.addActionListener(e -> calcular());

        pack();
        setLocationRelativeTo(null);
    }

    private void calcular() {
        try {
            double monto = Double.parseDouble(campoMonto.getText().trim());
            double finalAPagar = regla.aplicar(monto);
            areaResultado.append("Total ingresado: " + monto
                    + " | Total a pagar: " + finalAPagar + "\n");
        } catch (NumberFormatException ex) {
            areaResultado.append("Escribe un número válido, por ejemplo 12.5\n");
        }
    }
}