package org.gptswing.ejercicio1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularioUsuario extends JFrame {

        private Container container;
        private JTextField jNombre;
        private JTextField jEmail;
        private JTextField jEdad;


    public FormularioUsuario() {
        super("Formulario de Usuario");
        container = getContentPane();
        container.setLayout(new BorderLayout(20, 20));

        JPanel jDatos = new JPanel(new GridLayout(4,2));

        JLabel lb_Nombre = new JLabel("Nombre",SwingConstants.CENTER);
        jDatos.add(lb_Nombre);
        jNombre = new JTextField(2);
        jDatos.add(jNombre);

        JLabel lb_Email = new JLabel("Email", SwingConstants.CENTER);
        jDatos.add(lb_Email);
        jEmail = new JTextField(2);
        jDatos.add(jEmail);

        JLabel lb_Edad = new JLabel("Edad", SwingConstants.CENTER);
        jDatos.add(lb_Edad);
        jEdad = new JTextField(2);
        jDatos.add(jEdad);

        JLabel lb_Espacio = new JLabel("");
        jDatos.add(lb_Espacio);
        JButton jb_Guardar = new JButton("Guardar");
        jDatos.add(jb_Guardar);

        jb_Guardar.addActionListener(e -> {
            String mensaje = "";
            if (jNombre.getText().isEmpty() || jEmail.getText().isEmpty() || jEdad.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debe diligenciar todos los campos",
                        "Alerta", JOptionPane.WARNING_MESSAGE);
            } else {
                mensaje = mensaje.concat("Su nombre es: ").concat(jNombre.getText()
                        .concat("\nSu correo es: ").concat(jEmail.getText()
                                .concat("\nSu Edad es: ").concat(jEdad.getText())));

                JOptionPane.showMessageDialog(null, mensaje, "Datos", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        container.add(jDatos, BorderLayout.NORTH);
        setSize(200,200);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

    }

    public static void main(String[] args) {
        new FormularioUsuario();
    }

}
