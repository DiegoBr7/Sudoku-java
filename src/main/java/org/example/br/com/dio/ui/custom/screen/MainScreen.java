package org.example.br.com.dio.ui.custom.screen;

import org.example.br.com.dio.service.BoardService;
import org.example.br.com.dio.ui.custom.button.FinishGameButton;
import org.example.br.com.dio.ui.custom.button.ResetButton;
import org.example.br.com.dio.ui.custom.frame.MainFrame;
import org.example.br.com.dio.ui.custom.panel.MainPanel;
import static javax.swing.JOptionPane.showMessageDialog;



import javax.swing.*;
import java.awt.*;
import java.util.Map;

import static javax.swing.JOptionPane.*;
import static org.example.br.com.dio.model.GameStatusEnum.*;

public class MainScreen {

    private static final Dimension dimension = new Dimension(600, 600);

    private final BoardService boardService;

    private JButton finishGameButton;
    private JButton checkGameStatusButton;
    private JButton resetButton;

    public MainScreen(final Map<String, String> gameConfig) {
        this.boardService = new BoardService(gameConfig);
    }

    public void buildMainScreen() {
        JPanel mainPanel = new MainPanel(dimension);
        JFrame mainFrame = new MainFrame(dimension, mainPanel);

        addResetButton(mainPanel);
        addShowStatusButton(mainPanel);
        addFinishGameButton(mainPanel);

        mainPanel.validate();
        mainFrame.repaint();


    }

    private void addFinishGameButton(final JPanel mainPanel) {

         finishGameButton = new FinishGameButton(e -> {

            if (boardService.gameIsFinished()){
                JOptionPane.showMessageDialog(null,"Parabens voce concluiu o jogo");
                resetButton.setEnabled(false);
                checkGameStatusButton.setEnabled(false);
                finishGameButton.setEnabled(false);
            }else {
                JOptionPane.showMessageDialog(null,"Seu jogo tem erro");
            }

        });
            mainPanel.add(finishGameButton);
    }

    private void addCheckGameStatusButton(final JPanel mainPanel) {
            checkGameStatusButton = new FinishGameButton(e -> {
            var hasErrors = boardService.hasErrors();
            var gameStatus = boardService.getStatus();

            var message = switch (gameStatus) {
                case NON_STARTED -> "O jogo não foi iniciado";
                case INCOMPLETE -> "O jogo está incompleto";
                case COMPLETE -> "O jogo está completo";
            };

                message += hasErrors ? " e contém erros" : " e não contém erros";
                showMessageDialog(null, message);
            });
        mainPanel.add(MainScreen.this.checkGameStatusButton);
    }


    private void addShowStatusButton(JPanel mainPanel) {
        mainPanel.add(checkGameStatusButton);
    }

    private void addResetButton(JPanel mainPanel) {
         resetButton = new ResetButton(e -> {
            int dialogResult = JOptionPane.showConfirmDialog(
                    null,
                    "Deseja realmente reiniciar o jogo?",
                    "Limpar o jogo",
                    YES_NO_OPTION,
                    QUESTION_MESSAGE
            );
            if (dialogResult == 0){
                boardService.reset();
            }
        });

        mainPanel.add(resetButton);
    }


}
