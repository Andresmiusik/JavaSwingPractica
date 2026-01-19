package org.gptswing.ejercicio3;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;


public class GestionUsuariosSwing extends JFrame {

    Container container;
    JTextField jt_Nombre;
    JTextField jt_Correo;
    JTextField jt_Edad;
    JButton jb_Guardar;
    JButton jb_Mostrar;

    private List<Usuario> usuarios = new ArrayList<>();

    public GestionUsuariosSwing()  {

        container = getContentPane();
        JPanel jp_Campos = new JPanel(new GridLayout(4,2,10,10));
        jp_Campos.add(new JLabel("Nombre: "));
        jp_Campos.add(jt_Nombre = new JTextField(1));

        jp_Campos.add(new JLabel("Correo: "));
        jp_Campos.add(jt_Correo = new JTextField(1));

        jp_Campos.add(new JLabel("Edad: "));
        jp_Campos.add(jt_Edad = new JTextField(1));



        JTextArea jt_Usuarios =  new JTextArea("",5,2);

        JPanel jp_Usuarios = new JPanel(new GridLayout(10,2));
        jt_Usuarios.setVisible(false);
        jp_Usuarios.add(jt_Usuarios);

        jb_Mostrar = new JButton("Mostrar");
        jb_Mostrar.addActionListener(e ->{
            if (!usuarios.isEmpty()){
                jt_Usuarios.setVisible(true);
                jt_Usuarios.setText(usuarios.toString());
            } else {
                JOptionPane.showMessageDialog(null,"No hay usuarios aún");
            }
        });
        jp_Campos.add(jb_Mostrar);

        jb_Guardar = new JButton("Guardar");
        jb_Guardar.addActionListener(e-> {
            if (validarDatos()){
                Usuario u = new Usuario(jt_Nombre.getText(),jt_Correo.getText(), Integer.parseInt(jt_Edad.getText()));
                usuarios.add(u);
                limpiar();
            } else {
                JOptionPane.showMessageDialog(null , "Digite todos los datos", "Advertencia",JOptionPane.INFORMATION_MESSAGE);
            }
        });
        jp_Campos.add(jb_Guardar);

        container.add(jp_Usuarios, BorderLayout.CENTER);
        container.add(jp_Campos, BorderLayout.NORTH);
        pack();
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new GestionUsuariosSwing();
    }

    public boolean validarDatos(){
        // * Versión simplificada
        return !jt_Nombre.getText().isEmpty() && !jt_Correo.getText().isEmpty() && !jt_Edad.getText().isEmpty() && esNumero();
        /*
        if (jt_Nombre.getText().isEmpty() || jt_Correo.getText().isEmpty() || jt_Edad.getText().isEmpty()){
            return false;
        } else {
            return true;
        }
        */
    }

    public boolean esNumero(){
        try {
            Integer.parseInt(jt_Edad.getText());
            return true;
        } catch (NumberFormatException e){
            JOptionPane.showMessageDialog(null, "Digite solo números en la edad");
            jt_Edad.setText("");
            return false;
        }
    }

    public void limpiar(){
        jt_Nombre.setText("");
        jt_Edad.setText("");
        jt_Correo.setText("");
        jt_Nombre.grabFocus();
    }
}
