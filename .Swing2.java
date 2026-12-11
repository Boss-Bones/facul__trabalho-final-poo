import javax.swing.*;
import java.awt.*;

public class Swing2 {

    public static void main(String[] args) {
        // Toda criação de interface Swing deve rodar na Event Dispatch Thread
        SwingUtilities.invokeLater(Swing2::criarJanela);
    }

    private static void criarJanela() {
        JFrame frame = new JFrame("Exemplo de Containers");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // JToolBar no topo
        JToolBar toolBar = new JToolBar();
        toolBar.add(new JButton("Novo"));
        toolBar.add(new JButton("Abrir"));
        toolBar.add(new JButton("Salvar"));
        frame.add(toolBar, BorderLayout.NORTH);

        // JScrollPane envolvendo uma lista
        String[] itens = {"Clientes", "Produtos", "Pedidos", "Relatórios"};
        JScrollPane scrollLista = new JScrollPane(new JList<>(itens));

        // JTabbedPane com duas abas
        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Formulário", criarFormulario());
        abas.addTab("Notas", new JScrollPane(new JTextArea()));

        // JSplitPane dividindo lista e abas
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollLista, abas);
        split.setDividerLocation(160);
        frame.add(split, BorderLayout.CENTER);

        // JPanel no rodapé com botões alinhados à direita
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rodape.add(new JButton("Cancelar"));
        rodape.add(new JButton("OK"));
        frame.add(rodape, BorderLayout.SOUTH);

        frame.setSize(700, 450);
        frame.setLocationRelativeTo(null); // centraliza na tela
        frame.setVisible(true);
    }

    private static JPanel criarFormulario() {
        JPanel campos = new JPanel(new GridLayout(3, 2, 8, 8));
        campos.add(new JLabel("Nome:"));
        campos.add(new JTextField());
        campos.add(new JLabel("E-mail:"));
        campos.add(new JTextField());
        campos.add(new JLabel("Telefone:"));
        campos.add(new JTextField());

        // Painel externo para os campos não esticarem até o fim da aba
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        wrapper.add(campos, BorderLayout.NORTH);
        return wrapper;
    }
}