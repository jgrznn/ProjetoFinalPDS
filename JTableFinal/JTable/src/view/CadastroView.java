package view;

import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Font;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;

import model.Animal;

public class CadastroView extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JTextField txtBrinco;
    private JTextField txtNome;
    private JComboBox<String> cbRaca;
    private JRadioButton rbMacho;
    private JRadioButton rbFemea;
    private ButtonGroup grupoSexo;
    private JTextField txtPeso;
    private JTextField txtNascimento;
    private JComboBox<String> cbLote;
    private JCheckBox chkVacinado;

    private JButton btnGravar;
    private JButton btnEditar;
    private JButton btnApagar;
    private JButton btnLimpar;
    private JButton btnFechar;
    private JLabel lblStatus;

    private JTable tblAnimais;
    private AnimalTableModel modeloTabela;

    private static final Color COR_FUNDO = new Color(245, 238, 220);
    private static final Color COR_TEXTO = new Color(62, 39, 35);
    private static final Color COR_BOTAO = new Color(85, 107, 47);
    private static final Color COR_SELECAO = new Color(200, 215, 160);

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    CadastroView frame = new CadastroView();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public CadastroView() {
        setTitle("Controle de Rebanho");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 680, 500);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblBrinco = new JLabel("Brinco:");
        lblBrinco.setFont(new Font("Amiri", Font.PLAIN, 15));
        lblBrinco.setBounds(25, 20, 70, 20);
        contentPane.add(lblBrinco);

        txtBrinco = new JTextField();
        txtBrinco.setFont(new Font("Amiri", Font.PLAIN, 13));
        txtBrinco.setBounds(100, 20, 200, 22);
        contentPane.add(txtBrinco);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setFont(new Font("Amiri", Font.PLAIN, 15));
        lblNome.setBounds(25, 55, 70, 20);
        contentPane.add(lblNome);

        txtNome = new JTextField();
        txtNome.setFont(new Font("Amiri", Font.PLAIN, 13));
        txtNome.setBounds(100, 55, 200, 22);
        contentPane.add(txtNome);

        JLabel lblRaca = new JLabel("Raca:");
        lblRaca.setFont(new Font("Amiri", Font.PLAIN, 15));
        lblRaca.setBounds(25, 90, 70, 20);
        contentPane.add(lblRaca);

        cbRaca = new JComboBox<>();
        cbRaca.setFont(new Font("Amiri", Font.PLAIN, 13));
        cbRaca.setBounds(100, 90, 200, 22);
        cbRaca.addItem("Selecione...");
        cbRaca.addItem("Nelore");
        cbRaca.addItem("Angus");
        cbRaca.addItem("Holandesa");
        cbRaca.addItem("Girolando");
        cbRaca.addItem("Jersey");
        contentPane.add(cbRaca);

        JLabel lblSexo = new JLabel("Sexo:");
        lblSexo.setFont(new Font("Amiri", Font.PLAIN, 15));
        lblSexo.setBounds(25, 125, 70, 20);
        contentPane.add(lblSexo);

        rbMacho = new JRadioButton("Macho");
        rbMacho.setFont(new Font("Amiri", Font.PLAIN, 13));
        rbMacho.setOpaque(false);
        rbMacho.setBounds(100, 125, 90, 20);
        contentPane.add(rbMacho);

        rbFemea = new JRadioButton("Femea");
        rbFemea.setFont(new Font("Amiri", Font.PLAIN, 13));
        rbFemea.setOpaque(false);
        rbFemea.setBounds(200, 125, 90, 20);
        contentPane.add(rbFemea);

        grupoSexo = new ButtonGroup();
        grupoSexo.add(rbMacho);
        grupoSexo.add(rbFemea);

        JLabel lblPeso = new JLabel("Peso (kg):");
        lblPeso.setFont(new Font("Amiri", Font.PLAIN, 15));
        lblPeso.setBounds(325, 20, 90, 20);
        contentPane.add(lblPeso);

        txtPeso = new JTextField();
        txtPeso.setFont(new Font("Amiri", Font.PLAIN, 13));
        txtPeso.setBounds(420, 20, 200, 22);
        contentPane.add(txtPeso);

        JLabel lblNascimento = new JLabel("Nascimento:");
        lblNascimento.setFont(new Font("Amiri", Font.PLAIN, 15));
        lblNascimento.setBounds(325, 55, 90, 20);
        contentPane.add(lblNascimento);

        txtNascimento = new JTextField();
        txtNascimento.setFont(new Font("Amiri", Font.PLAIN, 13));
        txtNascimento.setBounds(420, 55, 200, 22);
        contentPane.add(txtNascimento);

        JLabel lblLote = new JLabel("Lote:");
        lblLote.setFont(new Font("Amiri", Font.PLAIN, 15));
        lblLote.setBounds(325, 90, 90, 20);
        contentPane.add(lblLote);

        cbLote = new JComboBox<>();
        cbLote.setFont(new Font("Amiri", Font.PLAIN, 13));
        cbLote.setBounds(420, 90, 200, 22);
        cbLote.addItem("Selecione...");
        cbLote.addItem("Pasto 1");
        cbLote.addItem("Pasto 2");
        cbLote.addItem("Confinamento");
        cbLote.addItem("Maternidade");
        contentPane.add(cbLote);

        chkVacinado = new JCheckBox("Vacinado");
        chkVacinado.setFont(new Font("Amiri", Font.PLAIN, 13));
        chkVacinado.setOpaque(false);
        chkVacinado.setBounds(420, 125, 120, 20);
        contentPane.add(chkVacinado);

        btnGravar = criarBotao("Gravar", 25, 175, 105);
        btnEditar = criarBotao("Editar", 140, 175, 105);
        btnApagar = criarBotao("Apagar", 255, 175, 105);
        btnLimpar = criarBotao("Limpar", 370, 175, 105);
        btnFechar = criarBotao("Fechar", 485, 175, 105);

        lblStatus = new JLabel(" ");
        lblStatus.setFont(new Font("Amiri", Font.PLAIN, 13));
        lblStatus.setBounds(25, 215, 590, 20);
        contentPane.add(lblStatus);

        modeloTabela = new AnimalTableModel();
        tblAnimais = new JTable(modeloTabela);
        tblAnimais.setFont(new Font("Amiri", Font.PLAIN, 13));
        tblAnimais.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblAnimais.setAutoCreateRowSorter(true);
        tblAnimais.setSelectionBackground(COR_SELECAO);
        tblAnimais.setSelectionForeground(COR_TEXTO);
        tblAnimais.getTableHeader().setBackground(COR_BOTAO);
        tblAnimais.getTableHeader().setForeground(Color.WHITE);

        tblAnimais.getColumnModel().getColumn(0).setPreferredWidth(60);
        tblAnimais.getColumnModel().getColumn(1).setPreferredWidth(90);
        tblAnimais.getColumnModel().getColumn(2).setPreferredWidth(90);
        tblAnimais.getColumnModel().getColumn(3).setPreferredWidth(60);
        tblAnimais.getColumnModel().getColumn(4).setPreferredWidth(65);
        tblAnimais.getColumnModel().getColumn(5).setPreferredWidth(85);
        tblAnimais.getColumnModel().getColumn(6).setPreferredWidth(95);
        tblAnimais.getColumnModel().getColumn(7).setPreferredWidth(65);

        JScrollPane scroll = new JScrollPane(tblAnimais);
        scroll.setBounds(25, 250, 615, 190);
        contentPane.add(scroll);

        aplicarCores();
    }

    private void aplicarCores() {
        contentPane.setBackground(COR_FUNDO);
        for (Component c : contentPane.getComponents()) {
            if (c instanceof JButton) {
                c.setBackground(COR_BOTAO);
                c.setForeground(Color.WHITE);
            } else if (c instanceof JLabel || c instanceof JRadioButton || c instanceof JCheckBox) {
                c.setForeground(COR_TEXTO);
            }
        }
    }

    private JButton criarBotao(String texto, int x, int y, int largura) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Amiri", Font.PLAIN, 13));
        botao.setBounds(x, y, largura, 25);
        contentPane.add(botao);
        return botao;
    }

    public JButton getBtnGravar() {
        return btnGravar;
    }

    public JButton getBtnEditar() {
        return btnEditar;
    }

    public JButton getBtnApagar() {
        return btnApagar;
    }

    public JButton getBtnLimpar() {
        return btnLimpar;
    }

    public JButton getBtnFechar() {
        return btnFechar;
    }

    public String getBrinco() {
        return txtBrinco.getText();
    }

    public String getNome() {
        return txtNome.getText();
    }

    public String getRaca() {
        Object item = cbRaca.getSelectedItem();
        return item == null ? null : item.toString();
    }

    public String getSexo() {
        if (rbMacho.isSelected()) return "Macho";
        if (rbFemea.isSelected()) return "Femea";
        return null;
    }

    public String getPeso() {
        return txtPeso.getText();
    }

    public String getNascimento() {
        return txtNascimento.getText();
    }

    public String getLote() {
        Object item = cbLote.getSelectedItem();
        return item == null ? null : item.toString();
    }

    public boolean isVacinado() {
        return chkVacinado.isSelected();
    }

    public Animal getAnimalSelecionado() {
        int linha = tblAnimais.getSelectedRow();
        if (linha == -1) {
            return null;
        }
        int linhaModelo = tblAnimais.convertRowIndexToModel(linha);
        return modeloTabela.getAnimal(linhaModelo);
    }

    public void preencherCampos(Animal a) {
        txtBrinco.setText(a.getBrinco());
        txtNome.setText(a.getNome());
        cbRaca.setSelectedItem(a.getRaca());
        rbMacho.setSelected(a.getSexo().equals("Macho"));
        rbFemea.setSelected(a.getSexo().equals("Femea"));
        txtPeso.setText(String.valueOf(a.getPeso()));
        txtNascimento.setText(a.getNascimento());
        cbLote.setSelectedItem(a.getLote());
        chkVacinado.setSelected(a.isVacinado());
    }

    public void limparCampos() {
        txtBrinco.setText("");
        txtNome.setText("");
        cbRaca.setSelectedIndex(0);
        grupoSexo.clearSelection();
        txtPeso.setText("");
        txtNascimento.setText("");
        cbLote.setSelectedIndex(0);
        chkVacinado.setSelected(false);
        tblAnimais.clearSelection();
        txtBrinco.requestFocus();
    }

    public void mostrarMensagem(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Confirmacao",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void mostrarErro(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Atencao",
                JOptionPane.WARNING_MESSAGE);
    }

    public boolean confirmar(String texto) {
        int opcao = JOptionPane.showConfirmDialog(this, texto, "Confirmar",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return opcao == JOptionPane.YES_OPTION;
    }

    public void atualizarStatus(String texto) {
        lblStatus.setText(texto);
    }

    public void atualizarTabela(List<Animal> lista) {
        modeloTabela.setLista(lista);
    }

    public void fechar() {
        dispose();
    }
}
