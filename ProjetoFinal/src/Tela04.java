import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Font;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.text.DecimalFormat; 
import java.util.List;

public class Tela04 extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextArea taRevisao;
    private static final double PRECO_POR_LANCHE = 40.0;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Tela04 frame = new Tela04();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Tela04() {
        setTitle("Revisão do Pedido");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 835, 625);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblRevisao = new JLabel("Revisão do Pedido");
        lblRevisao.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblRevisao.setBounds(322, 61, 200, 25);
        contentPane.add(lblRevisao);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(197, 178, 438, 280); 
        contentPane.add(scrollPane);

        taRevisao = new JTextArea();
        scrollPane.setViewportView(taRevisao);
        taRevisao.setEditable(false);

        JButton btFinalizar = new JButton("Finalizar");
        btFinalizar.setBounds(499, 500, 90, 23);
        btFinalizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Carrinho.limparCarrinho();

                JOptionPane.showMessageDialog(null,
                        "Seu pedido foi realizado com sucesso!",
                        "Pedido Finalizado",
                        JOptionPane.INFORMATION_MESSAGE);

                System.exit(0);
            }
        });
        contentPane.add(btFinalizar);

        JButton btCancelar = new JButton("Cancelar");
        btCancelar.setBounds(223, 500, 90, 23);
        btCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Carrinho.pedidoEmEdicao = null;
                dispose();
            }
        });
        contentPane.add(btCancelar);

        atualizarTexto();
    }

    private void atualizarTexto() {
        StringBuilder sb = new StringBuilder();
        List<Pedido> pedidos = Carrinho.listaDePedidos;

        DecimalFormat df = new DecimalFormat("R$ #,##0.00");

        if (pedidos.isEmpty()) {
            sb.append("O carrinho de pedidos está vazio.");
        } else {

            for (Pedido pedido : pedidos) {
                sb.append("Lanche ").append(pedido.getNumeroLanche())
                  .append(": ").append(pedido.getNomeLanche()).append("\n");

                List<String> modificacoes = pedido.getModificacoesFormatadas();
                if (modificacoes.isEmpty()) {
                    sb.append("  - Sem modificações adicionais.\n");
                } else {
                    for (String mod : modificacoes) {
                        sb.append("  - ").append(mod).append("\n");
                    }
                }
                sb.append("\n"); 
            }

            int totalLanches = pedidos.size();
            double valorTotal = totalLanches * PRECO_POR_LANCHE;

            sb.append("\n===================================\n");
            sb.append("Número de Lanches: ").append(totalLanches).append("\n");
            sb.append("Valor por Lanche: ").append(df.format(PRECO_POR_LANCHE)).append("\n");
            sb.append("VALOR TOTAL DO PEDIDO: ").append(df.format(valorTotal)).append("\n");
            sb.append("===================================\n");
        }

        taRevisao.setText(sb.toString());
    }
}
