package com.mycompany.juegogato;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JuegoGato extends JFrame implements ActionListener {

    private JButton[][] botones = new JButton[3][3];
    private String turno = "X";

    public JuegoGato() {
        setTitle("Juego del Gato");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));

        // Crear botones
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botones[i][j] = new JButton("");
                botones[i][j].setFont(new Font("Arial", Font.BOLD, 40));
                botones[i][j].addActionListener(this);
                panel.add(botones[i][j]);
            }
        }

        JButton reiniciar = new JButton("Reiniciar");
        reiniciar.addActionListener(e -> reiniciarJuego());

        add(panel, BorderLayout.CENTER);
        add(reiniciar, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton boton = (JButton) e.getSource();

        if (boton.getText().equals("")) {
            boton.setText(turno);

            if (hayGanador()) {
                JOptionPane.showMessageDialog(this, "Ganó " + turno);
                reiniciarJuego();
            } else {
                turno = turno.equals("X") ? "O" : "X";
            }
        }
    }

    private boolean hayGanador() {

        // Filas y columnas
        for (int i = 0; i < 3; i++) {
            if (!botones[i][0].getText().equals("") &&
                botones[i][0].getText().equals(botones[i][1].getText()) &&
                botones[i][1].getText().equals(botones[i][2].getText()))
                return true;

            if (!botones[0][i].getText().equals("") &&
                botones[0][i].getText().equals(botones[1][i].getText()) &&
                botones[1][i].getText().equals(botones[2][i].getText()))
                return true;
        }

        // Diagonales
        if (!botones[0][0].getText().equals("") &&
            botones[0][0].getText().equals(botones[1][1].getText()) &&
            botones[1][1].getText().equals(botones[2][2].getText()))
            return true;

        if (!botones[0][2].getText().equals("") &&
            botones[0][2].getText().equals(botones[1][1].getText()) &&
            botones[1][1].getText().equals(botones[2][0].getText()))
            return true;

        return false;
    }

    private void reiniciarJuego() {
        turno = "X";
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                botones[i][j].setText("");
    }

    public static void main(String[] args) {
        new JuegoGato();
    }
}
