import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JList;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Tela02 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JTextField tfNomeLanche;
	private JTextField tfPreco;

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
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 230, 618, 159);
		contentPane.add(scrollPane);
		
		table = new JTable();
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
		btAdiciona.setBounds(232, 184, 126, 23);
		contentPane.add(btAdiciona);

	}
}
