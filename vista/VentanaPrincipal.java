package vista;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import modelo.Bebida;
import modelo.Comida;
import modelo.DescuentoPorMonto;
import modelo.Producto;
import modelo.ReglaDescuento;
import persistencia.BaseDatos;

public class VentanaPrincipal extends JFrame {

    private JTextField campoMonto = new JTextField(10);
    private JButton botonCalcular = new JButton("Calcular Descuento");
    private JTextArea areaResultado = new JTextArea(8, 30);
    private JComboBox<Producto> listaProductos = new JComboBox<>();
    private ReglaDescuento regla = new DescuentoPorMonto();

    public VentanaPrincipal() {
        setTitle("Cafetería - Calculadora de descuentos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        listaProductos.addItem(new Bebida("Café latte", 4.50, "grande"));
        listaProductos.addItem(new Bebida("Jugo de naranja", 3.80, "mediano"));
        listaProductos.addItem(new Comida("Sándwich de pollo", 12.00, true));
        listaProductos.addItem(new Comida("Ensalada de frutas", 5.00, false));

        JPanel panelProducto = new JPanel();
        panelProducto.add(new JLabel("Producto:"));
        panelProducto.add(listaProductos);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Total de la compra:"));
        panel.add(campoMonto);
        panel.add(botonCalcular);

        JPanel arriba = new JPanel(new BorderLayout());
        arriba.add(panelProducto, BorderLayout.NORTH);
        arriba.add(panel, BorderLayout.CENTER);

        areaResultado.setEditable(false);

        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        areaResultado.append(BaseDatos.probarConexion() + "\n");

        listaProductos.addActionListener(e -> {
            Producto elegido = (Producto) listaProductos.getSelectedItem();
            if (elegido != null) {
                campoMonto.setText(String.valueOf(elegido.getPrecio()));
                areaResultado.append("Elegiste: " + elegido.descripcion() + "\n");
            }
        });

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