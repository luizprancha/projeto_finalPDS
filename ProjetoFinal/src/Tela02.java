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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Tela02 extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable table;
    private JTextField tfNomeLanche;
    private DefaultTableModel tableModel;
    private int contador = 1; // ID do Lanche para a tabela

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

    public Tela02() {
        setTitle("Lanches");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 885, 615);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        setLocationRelativeTo(null);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(0, 326, 869, 250);
        contentPane.add(scrollPane);

        tableModel = new DefaultTableModel();
        tableModel.addColumn("Lanche");
        tableModel.addColumn("Nome");
        tableModel.addColumn("Preço");

        table = new JTable(tableModel);
        scrollPane.setViewportView(table);

        // Quando clicar em uma linha, abre a Tela03
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int linhaSelecionada = table.getSelectedRow();

                if (linhaSelecionada != -1) {
                    int idDoLanche = (int) table.getValueAt(linhaSelecionada, 0);

                    Pedido pedidoSelecionado = null;

                    // Procura o pedido na lista SEM stream e SEM lambda
                    for (Pedido p : Carrinho.listaDePedidos) {
                        if (p.getNumeroLanche() == idDoLanche) {
                            pedidoSelecionado = p;
                            break;
                        }
                    }

                    if (pedidoSelecionado != null) {
                        Carrinho.pedidoEmEdicao = pedidoSelecionado;

                        Tela03 tela03 = new Tela03();
                        tela03.setVisible(true);
                    }
                }
            }
        });

        JLabel lblNewLabel = new JLabel("Nome do lanche:");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNewLabel.setBounds(283, 161, 120, 19);
        contentPane.add(lblNewLabel);

        tfNomeLanche = new JTextField();
        tfNomeLanche.setBounds(510, 162, 126, 20);
        contentPane.add(tfNomeLanche);
        tfNomeLanche.setColumns(10);

        JButton btAdiciona = new JButton("Adicionar lanche");
        btAdiciona.setBounds(134, 269, 154, 23);
        contentPane.add(btAdiciona);

        // Abre a Tela04
        JButton btnNewButton = new JButton("Comprar");
        btnNewButton.setBounds(655, 269, 126, 23);
        contentPane.add(btnNewButton);

        btnNewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Tela04 tela04 = new Tela04();
                tela04.setVisible(true);
            }
        });

        // Cria um novo pedido e adiciona na tabela
        btAdiciona.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String nomeLanche = tfNomeLanche.getText();

                if (!nomeLanche.isEmpty()) {
                    Pedido novoPedido = new Pedido(contador, nomeLanche);
                    Carrinho.adicionarPedido(novoPedido);

                    tableModel.addRow(new Object[]{contador, nomeLanche, 40.0});

                    contador++;
                    tfNomeLanche.setText("");
                }
            }
        });

        JLabel lblNewLabel_1 = new JLabel("X - Burguer");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_1.setBounds(70, 28, 113, 23);
        contentPane.add(lblNewLabel_1);

        JLabel lblNewLabel_2 = new JLabel("X - Salada");
        lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_2.setBounds(70, 73, 91, 39);
        contentPane.add(lblNewLabel_2);

        JLabel lblNewLabel_3 = new JLabel("X - Egg");
        lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_3.setBounds(267, 76, 84, 33);
        contentPane.add(lblNewLabel_3);

        JLabel lblNewLabel_4 = new JLabel("X - Dog");
        lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_4.setBounds(267, 23, 91, 33);
        contentPane.add(lblNewLabel_4);

        JLabel lblNewLabel_5 = new JLabel("X - Frango");
        lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_5.setBounds(438, 23, 113, 33);
        contentPane.add(lblNewLabel_5);

        JLabel lblNewLabel_6 = new JLabel("X - Calabresa");
        lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_6.setBounds(438, 81, 138, 23);
        contentPane.add(lblNewLabel_6);

        JLabel lblNewLabel_7 = new JLabel("X - Bacon");
        lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_7.setBounds(668, 20, 113, 39);
        contentPane.add(lblNewLabel_7);

        JLabel lblNewLabel_8 = new JLabel("X - Tudo");
        lblNewLabel_8.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_8.setBounds(661, 73, 120, 39);
        contentPane.add(lblNewLabel_8);
    }
}
