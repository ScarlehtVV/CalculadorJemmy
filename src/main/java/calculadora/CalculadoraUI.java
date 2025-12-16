package calculadora;

import javax.swing.*;
import java.awt.*;

public class CalculadoraUI extends JFrame {

    private JTextField display;
    private CalculadoraLogica logica;

    public CalculadoraUI() {
        logica = new CalculadoraLogica();
        initUI();
    }

    private void initUI() {
        setTitle("Calculadora");
        setSize(300, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 4));

        String[] botones = {
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0","C","=","+"
        };

        for (String texto : botones) {
            JButton btn = new JButton(texto);
            btn.addActionListener(e -> manejarAccion(texto));
            panel.add(btn);
        }

        add(panel);
    }

    private void manejarAccion(String texto) {
        if (texto.matches("\\d")) {
            display.setText(display.getText().equals("0") ? texto : display.getText() + texto);
        } else if (texto.equals("C")) {
            logica.reset();
            display.setText("0");
        } else if (texto.equals("=")) {
            logica.introducirNumero(Double.parseDouble(display.getText()));
            display.setText(String.valueOf(logica.getResultado()));
        } else {
            logica.introducirNumero(Double.parseDouble(display.getText()));
            logica.setOperador(texto);
            display.setText("0");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculadoraUI().setVisible(true));
    }
}
