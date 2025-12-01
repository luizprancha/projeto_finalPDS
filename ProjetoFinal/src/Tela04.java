import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Tela04 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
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

	/**
	 * Create the frame.
	 */
	public Tela04() {
		setTitle("Revisão");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Revisão");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel.setBounds(173, 11, 123, 32);
		contentPane.add(lblNewLabel);
		
		JTextArea taRevisao = new JTextArea();
		taRevisao.setBounds(66, 67, 301, 124);
		contentPane.add(taRevisao);
		
		JButton btFinalizarPedido = new JButton("Finalizar");
		btFinalizarPedido.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btFinalizarPedido.setBounds(301, 216, 89, 23);
		contentPane.add(btFinalizarPedido);
		
		JButton btCancelar = new JButton("Cancelar");
		btCancelar.setBounds(37, 216, 89, 23);
		contentPane.add(btCancelar);

	}
}
