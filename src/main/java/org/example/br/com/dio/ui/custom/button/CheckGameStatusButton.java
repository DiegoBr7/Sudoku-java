package org.example.br.com.dio.ui.custom.button;

import javax.swing.*;

public class CheckGameStatusButton extends JButton {

    public CheckGameStatusButton(final Action actionListener){
        this.setText("Verificar jogo");
        this.addActionListener(actionListener);
    }


}
