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
import java.util.List;
import java.text.DecimalFormat; 

public class Tela04 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextArea taRevisao;
    private static final double PRECO_POR_LANCHE = 40.0;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Tela04 frame = new Tela04();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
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
		btFinalizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Carrinho.limparCarrinho(); 
				
				// mensagem de sucesso
                JOptionPane.showMessageDialog(null, 
                    "Seu pedido foi realizado com sucesso!", 
                    "Pedido Finalizado", 
                    JOptionPane.INFORMATION_MESSAGE);
                
				System.exit(0); // Fecha todas as telas 
			}
		});
		btFinalizar.setBounds(499, 500, 90, 23);
		contentPane.add(btFinalizar);

		JButton btCancelar = new JButton("Cancelar");
		btCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Carrinho.pedidoEmEdicao = null; 
				dispose(); // fecha a tela 
			}
		});
		btCancelar.setBounds(223, 500, 90, 23);
		contentPane.add(btCancelar);

		atualizarTexto(); // gerar e exibir o resumo completo e formatado do pedido atual
	}

	private void atualizarTexto() {
		StringBuilder sb = new StringBuilder(); //Cria um objeto para construir o texto final do resumo
		List<Pedido> pedidos = Carrinho.listaDePedidos;// pega a lista de todos os pedidos que estão no "carrinho"
        
        DecimalFormat df = new DecimalFormat("R$ #,##0.00");
		
		if (pedidos.isEmpty()) { //Se a lista estiver vazia ele adiciona a mensagem
			sb.append("O carrinho de pedidos está vazio.");
		} else {
			sb.append("");
			
			for (Pedido pedido : pedidos) { //Itera sobre cada objeto Pedido na lista
				sb.append("Lanche ").append(pedido.getNumeroLanche())
				  .append(": ").append(pedido.getNomeLanche()).append("\n");

				List<String> modificacoes = pedido.getModificacoesFormatadas(); //Verifica a lista de modificações
				if (modificacoes.isEmpty()) {
					sb.append("  - Sem modificações adicionais.\n");
				} else {
					for (String mod : modificacoes) {
						sb.append("  - ").append(mod).append("\n");
					}
				}
				sb.append("\n"); 
			}

            // --- CÁLCULO E EXIBIÇÃO DO VALOR TOTAL ---
            int totalLanches = pedidos.size(); //Conta quantos lanches existem.
            double valorTotal = totalLanches * PRECO_POR_LANCHE; //Calcula o valor total
            
            sb.append("\n===================================\n");
            sb.append("Número de Lanches: ").append(totalLanches).append("\n");
            sb.append("Valor por Lanche: ").append(df.format(PRECO_POR_LANCHE)).append("\n");
            sb.append("VALOR TOTAL DO PEDIDO: ").append(df.format(valorTotal)).append("\n");
            sb.append("===================================\n");
		}

		taRevisao.setText(sb.toString()); //Define todo o texto construído pelo StringBuilder como o conteúdo do componente de texto na interface
	}
}