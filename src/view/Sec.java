package src.view;

import java.awt.Component;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Sec extends JFrame {
    private JLabel txt_add;
    private JLabel txt_rm;
    private JLabel txt_save;

    public Sec() {
        // Configura a janela
        super("Opções");
        this.setSize(250, 200);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // fecha só esta janela
        
        // Coluna com os textos
        JPanel coluna = new JPanel();
        coluna.setLayout(new BoxLayout(coluna, BoxLayout.Y_AXIS));
        coluna.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // margem interna
        this.add(coluna);

        coluna.add(Box.createVerticalGlue()); // centraliza na vertical (topo)

        this.txt_add = criarTexto("Add");
        coluna.add(txt_add);
        coluna.add(Box.createVerticalStrut(15));

        this.txt_rm = criarTexto("Rm");
        coluna.add(txt_rm);
        coluna.add(Box.createVerticalStrut(15));

        this.txt_save = criarTexto("Save");
        coluna.add(txt_save);

        coluna.add(Box.createVerticalGlue()); // centraliza na vertical (base)
    }

    private JLabel criarTexto(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setAlignmentX(Component.CENTER_ALIGNMENT); // centraliza na horizontal
        return label;
    }
}