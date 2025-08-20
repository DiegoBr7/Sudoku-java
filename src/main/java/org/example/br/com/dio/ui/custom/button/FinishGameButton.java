package org.example.br.com.dio.ui.custom.button;

import javax.swing.*;
import java.awt.event.ActionListener;

public class FinishGameButton extends JButton {

    public void FinishGameButton(final ActionListener actionListener){
        this.setText("Concluir" );
        this.addActionListener(actionListener);
    }

    public FinishGameButton() {
        super("Finalizar Jogo");
    }

    public FinishGameButton(ActionListener actionListener) {
        super("Finalizar Jogo");
        addActionListener(actionListener);
    }

}
