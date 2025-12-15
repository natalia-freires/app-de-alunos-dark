import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AppCompletoNBF extends JFrame {

    // ---------------- BOTÃO ARREDONDADO ----------------
    class RoundedButton extends JButton {

        private Color normalColor = new Color(180, 120, 255);
        private Color hoverColor = new Color(210, 150, 255);
        private boolean hovering = false;

        public RoundedButton(String text) {
            super(text);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setForeground(Color.WHITE);
            setFont(new Font("Arial", Font.BOLD, 14));

            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    hovering = true;
                    repaint();
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    hovering = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(hovering ? hoverColor : normalColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

            super.paintComponent(g2);
            g2.dispose();
        }
    }

    // ---------------- Componentes do CRUD ----------------
    private JTable tabela;
    private DefaultTableModel model;
    private JTextField campoNome;
    private JTextField campoIdade;
    private JTextField campoTurma;

    // ------------------- CONSTRUTOR PRINCIPAL -------------------
    public AppCompletoNBF() {
        criarTelaCRUD();
    }

    // ------------------- TELA CRUD -------------------
    private void criarTelaCRUD() {
        setTitle("School System");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color lilas = new Color(35, 0, 70);
        Color lilasClaro = new Color(180, 120, 255);
        Color textoClaro = new Color(230, 210, 255);

        getContentPane().setBackground(lilas);

        model = new DefaultTableModel(new String[]{"Nome", "Idade", "Turma"}, 0);
        tabela = new JTable(model);
        tabela.setBackground(new Color(50, 0, 100));
        tabela.setForeground(Color.WHITE);
        tabela.setSelectionBackground(lilasClaro);

        campoNome = new JTextField(15);
        campoIdade = new JTextField(5);
        campoTurma = new JTextField(10);

        RoundedButton btnAdicionar = new RoundedButton("Adicionar");
        RoundedButton btnEditar = new RoundedButton("Editar");
        RoundedButton btnExcluir = new RoundedButton("Excluir");

        JPanel form = new JPanel();
        form.setBackground(lilas);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setForeground(textoClaro);
        JLabel lblIdade = new JLabel("Idade:");
        lblIdade.setForeground(textoClaro);
        JLabel lblTurma = new JLabel("Turma:");
        lblTurma.setForeground(textoClaro);

        form.add(lblNome);
        form.add(campoNome);
        form.add(lblIdade);
        form.add(campoIdade);
        form.add(lblTurma);
        form.add(campoTurma);
        form.add(btnAdicionar);

        JScrollPane scroll = new JScrollPane(tabela);

        JPanel botoes = new JPanel();
        botoes.setBackground(lilas);
        botoes.add(btnEditar);
        botoes.add(btnExcluir);

        add(form, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);

        btnAdicionar.addActionListener(e -> adicionarAluno());
        btnEditar.addActionListener(e -> editarAluno());
        btnExcluir.addActionListener(e -> excluirAluno());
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
            JOptionPane.showMessageDialog(this, "Selecione um aluno!");
            return;
        }

        model.setValueAt(JOptionPane.showInputDialog("Novo nome:", model.getValueAt(row, 0)), row, 0);
        model.setValueAt(JOptionPane.showInputDialog("Nova idade:", model.getValueAt(row, 1)), row, 1);
        model.setValueAt(JOptionPane.showInputDialog("Nova turma:", model.getValueAt(row, 2)), row, 2);
    }

    private void excluirAluno() {
        int row = tabela.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um aluno!");
            return;
        }
        model.removeRow(row);
    }

    // ---------------- SPLASH SCREEN ----------------
    static class SplashPanel extends JPanel {
        int progress = 0;

        public SplashPanel() {
            setPreferredSize(new Dimension(450, 280));
            setBackground(new Color(25, 0, 50));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(new Color(35, 0, 70));
            g2.fillRoundRect(20, 20, getWidth() - 40, getHeight() - 40, 50, 50);

            g2.setColor(new Color(210, 160, 255));
            g2.setFont(new Font("Arial", Font.BOLD, 32));

            String title = "School System";
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(title)) / 2;

            g2.drawString(title, x, 120);

            g2.setColor(Color.WHITE);
            g2.drawRoundRect(80, 150, 290, 25, 50, 50);

            g2.setColor(new Color(180, 120, 255));
            g2.fillRoundRect(80, 150, progress, 25, 50, 50);
        }
    }

    // ---------------- MAIN COM SPLASH ----------------
    public static void main(String[] args) {

        JFrame splashFrame = new JFrame();
        SplashPanel splash = new SplashPanel();

        splashFrame.setUndecorated(true);
        splashFrame.add(splash);
        splashFrame.pack();
        splashFrame.setLocationRelativeTo(null);
        splashFrame.setVisible(true);

        new Timer(20, e -> {
            if (splash.progress < 290) {
                splash.progress += 3;
                splash.repaint();
            } else {
                ((Timer) e.getSource()).stop();
                splashFrame.dispose();

                new AppCompletoNBF().setVisible(true);
            }
        }).start();
    }
}
