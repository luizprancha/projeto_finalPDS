import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Tela02 extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable table;
    private JTextField tfNomeLanche;
    private JTextField tfPreco;
    private DefaultTableModel tableModel;  // Modelo da tabela
    private int contador = 1;  // Contador para a numeração dos lanches

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Tela02 frame = new Tela02();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Tela02() {
        setTitle("Cadastro lanche");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 634, 428);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        setLocationRelativeTo(null);
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(0, 230, 618, 159);
        contentPane.add(scrollPane);
        
        // Criar o modelo da tabela com a nova coluna "ID"
        tableModel = new DefaultTableModel();
        tableModel.addColumn("Lanche");
        tableModel.addColumn("Nome");
        tableModel.addColumn("Preço");
        
        // Criar a tabela com o modelo
        table = new JTable(tableModel);
        scrollPane.setViewportView(table);
        
        JLabel lblNewLabel = new JLabel("Nome do lanche:");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNewLabel.setBounds(107, 46, 120, 19);
        contentPane.add(lblNewLabel);
        
        tfNomeLanche = new JTextField();
        tfNomeLanche.setBounds(343, 47, 126, 20);
        contentPane.add(tfNomeLanche);
        tfNomeLanche.setColumns(10);
        
        tfPreco = new JTextField();
        tfPreco.setBounds(343, 111, 126, 20);
        contentPane.add(tfPreco);
        tfPreco.setColumns(10);
        
        JLabel lblNewLabel_1 = new JLabel("Preço:");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNewLabel_1.setBounds(107, 112, 120, 14);
        contentPane.add(lblNewLabel_1);
        
        JButton btAdiciona = new JButton("Adicionar lanche");
        btAdiciona.setBounds(232, 184, 154, 23);
        contentPane.add(btAdiciona);
        
        // Adicionar ação ao botão
        btAdiciona.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Capturar os valores dos campos de texto
                String nomeLanche = tfNomeLanche.getText();
                String preco = tfPreco.getText();
                
                // Adicionar os dados à tabela com o ID incrementado
                if (!nomeLanche.isEmpty() && !preco.isEmpty()) {
                    tableModel.addRow(new Object[]{contador, nomeLanche, preco});
                    contador++;  // Incrementa o contador para o próximo lanche
                    tfNomeLanche.setText(""); // Limpar campo de nome
                    tfPreco.setText(""); // Limpar campo de preço
                } else {
                    // Mensagem de erro simples se algum campo estiver vazio
                    System.out.println("Por favor, preencha todos os campos.");
                }
            }
        });
    }
}