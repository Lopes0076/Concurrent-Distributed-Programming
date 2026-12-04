package iscot.client.gui;

import javax.swing.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Historico extends JFrame {

    private JTextArea texto;

    public Historico(String titulo) {

        super(titulo);

        texto = new JTextArea();
        texto.setEditable(false);

        JScrollPane scroll = new JScrollPane(texto);

        add(scroll);

        setSize(400, 300);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
    }

    public void adicionarAcao(String acao) {

        String hora = LocalTime.now().format(
            DateTimeFormatter.ofPattern("HH:mm:ss")
        );

        texto.append(acao + " - " + hora + "\n");
    }
}