package org.gptswing.ejercicio2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class CalculadoraSimple extends JFrame {

    private Container container;
    private JTextField jt_n1;
    private JTextField jt_n2;
    private JLabel jl_resultado;
    private JButton jb_Suma;
    private JButton jb_Resta;
    private JButton jb_Multi;
    private JButton jb_Divic;



    public CalculadoraSimple() {

        super("Calculadora");


        container = getContentPane();
        container.setLayout(new BorderLayout(20,20));

        JPanel datos = new JPanel(new GridLayout(3,3,20,20));
        jt_n1 = new JTextField(2);
        jt_n2 = new JTextField(2);
        jl_resultado = new JLabel("0");

        datos.add( new JLabel("Número 1"));
        datos.add(jt_n1);
        datos.add(new JLabel("Número 2"));
        datos.add(jt_n2);
        datos.add(new JLabel(""));
        datos.add(jl_resultado);

        JPanel operations = new JPanel(new GridLayout(4,1,0,5));
        jb_Suma = new JButton("+");
        jb_Suma.addActionListener(e -> {
            jl_resultado.setText(operar(e).toString());
        });
        operations.add(jb_Suma);

        jb_Resta = new JButton("-");
        jb_Resta.addActionListener(e -> {
            jl_resultado.setText(operar(e).toString());
        });
        operations.add(jb_Resta);

        jb_Multi = new JButton("*");
        jb_Multi.addActionListener( e -> {
            jl_resultado.setText(operar(e).toString());
        });
        jb_Multi.setActionCommand("Multi");
        operations.add(jb_Multi);

        jb_Divic = new JButton("/");
        jb_Divic.addActionListener(e -> {
            jl_resultado.setText(operar(e).toString());
        });
        operations.add(jb_Divic);

        container.add(datos,BorderLayout.WEST);
        container.add(operations,BorderLayout.EAST);
        pack();
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new CalculadoraSimple();
    }

    public boolean comprobarDatos(){
        if (jt_n1.getText().isBlank() || jt_n2.getText().isBlank()){
            JOptionPane.showMessageDialog(null,"Diligencia todos los datos","Mensaje", JOptionPane.INFORMATION_MESSAGE);
            return false;
        } else if (!esNumero()) {
            JOptionPane.showMessageDialog(null,"Digita solo números","Mensaje", JOptionPane.INFORMATION_MESSAGE);
            return false;
        } else {
            return true;
        }
    }

    public boolean esNumero(){
        try{
            Integer.parseInt(jt_n1.getText());
            Integer.parseInt(jt_n2.getText());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public void limpiar(){
        jt_n1.setText("");
        jt_n2.setText("");
        jt_n1.grabFocus();
    }

    public Double operar (ActionEvent op){

        String cmd = op.getActionCommand();
        if (comprobarDatos()){
             Double a = Double.parseDouble(jt_n1.getText());;
             Double b = Double.parseDouble(jt_n2.getText());;
            if (op.getSource() == jb_Suma){
                limpiar();
                return  a + b;
            } else if (op.getSource() == jb_Resta) {
                limpiar();
                return a - b;
            } else if (op.getSource() == jb_Multi) {
                limpiar();
                return a * b;
            } else if (op.getSource() == jb_Divic) {
                if (b == 0d){
                    JOptionPane.showMessageDialog(null,"No se puede dividir por 0"
                            ,"Mensaje"
                            , JOptionPane.INFORMATION_MESSAGE);
                    jt_n2.setText("");
                    jt_n2.grabFocus();
                    return 0d;
                } else {
                    limpiar();
                    return a / b;
                }
            }
        }
        return 0.0;
    }
}
