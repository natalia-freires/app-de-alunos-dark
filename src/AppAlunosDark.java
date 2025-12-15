import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AppAlunosDark extends JFrame {

    private JTable tabela;
    private DefaultTableModel model;

    private JTextField campoNome;
    private JTextField campoIdade;
    private JTextField campoTurma;

    public AppAlunosDark() {

        // -------- PALETA DARK LILÁS --------
        Color fundo = new Color(20, 0, 35);
        Color lilasMedio = new Color(150, 60, 255);
        Color lilasEscuro = new Color(90, 20, 160);
        Color texto = new Color(230, 200, 255);

        setTitle("Sistema de Alunos - Versão Dark");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(fundo);

        model = new DefaultTableModel(new String[]{"Nome", "Idade", "Turma"}, 0);
        tabela = new JTable(model);

        tabela.setBackground(new Color(35, 0, 60));
        tabela.setForeground(texto);
        tabela.setSelectionBackground(lilasEscuro);
        tabela.setSelectionForeground(Color.WHITE);
        tabela.setGridColor(lilasMedio);
        tabela.setRowHeight(28);

        campoNome = criarCampoDark();
        campoIdade = criarCampoDark();
        campoTurma = criarCampoDark();

        JButton btnAdicionar = criarBotao("Adicionar");
        JButton btnEditar = criarBotao("Editar");
        JButton btnExcluir = criarBotao("Excluir");

        // Painel superior
        JPanel form = criarPainelDark();
        form.add(criarLabel("Nome:"));
        form.add(campoNome);
        form.add(criarLabel("Idade:"));
        form.add(campoIdade);
        form.add(criarLabel("Turma:"));
        form.add(campoTurma);
        form.add(btnAdicionar);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createLineBorder(lilasMedio, 2));
        scroll.getViewport().setBackground(new Color(35, 0, 60));

        // Painel inferior
        JPanel botoes = criarPainelDark();
        botoes.add(btnEditar);
        botoes.add(btnExcluir);

        add(form, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);

        // AÇÕES
        btnAdicionar.addActionListener(e -> adicionarAluno());
        btnEditar.addActionListener(e -> editarAluno());
        btnExcluir.addActionListener(e -> excluirAluno());
    }

    private JTextField criarCampoDark() {
        JTextField campo = new JTextField(10);
        campo.setBackground(new Color(60, 0, 90));
        campo.setForeground(new Color(220, 180, 255));
        campo.setCaretColor(Color.WHITE);
        campo.setBorder(BorderFactory.createLineBorder(new Color(150, 60, 255), 2));
        return campo;
    }

    private JPanel criarPainelDark() {
        JPanel p = new JPanel();
        p.setBackground(new Color(40, 0, 60));
        return p;
    }

    private JLabel criarLabel(String txt) {
        JLabel l = new JLabel(txt);
        l.setForeground(new Color(220, 180, 255));
        return l;
    }

    private JButton criarBotao(String nome) {
        JButton b = new JButton(nome);
        b.setBackground(new Color(150, 60, 255));
        b.setForeground(Color.WHITE);
        b.setBorder(BorderFactory.createLineBorder(new Color(230, 200, 255)));
        b.setFocusPainted(false);
        return b;
    }

    private void adicionarAluno() {
        String nome = campoNome.getText().trim();
        String idade = campoIdade.getText().trim();
        String turma = campoTurma.getText().trim();

        if (nome.isEmpty() || idade.isEmpty() || turma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return;
        }

        model.addRow(new Object[]{nome, idade, turma});
        campoNome.setText("");
        campoIdade.setText("");
        campoTurma.setText("");
    }

    private void editarAluno() {
        int row = tabela.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um aluno para editar!");
            return;
        }

        String novoNome = JOptionPane.showInputDialog(this, "Novo nome:", model.getValueAt(row, 0));
        String novaIdade = JOptionPane.showInputDialog(this, "Nova idade:", model.getValueAt(row, 1));
        String novaTurma = JOptionPane.showInputDialog(this, "Nova turma:", model.getValueAt(row, 2));

        if (novoNome != null && novaIdade != null && novaTurma != null) {
            model.setValueAt(novoNome, row, 0);
            model.setValueAt(novaIdade, row, 1);
            model.setValueAt(novaTurma, row, 2);
        }
    }

    private void excluirAluno() {
        int row = tabela.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um aluno para excluir!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Deseja realmente excluir?");

        if (confirm == JOptionPane.YES_OPTION) {
            model.removeRow(row);
        }
    }
}
