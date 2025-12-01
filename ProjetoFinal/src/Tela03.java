import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.JButton;

public class Tela03 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela03 frame = new Tela03();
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
	public Tela03() {
		setTitle("Tela de modificação");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Retirar");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel.setBounds(52, 11, 46, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Adicionar");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(263, 11, 91, 14);
		contentPane.add(lblNewLabel_1);
		
		JCheckBox cbTomate = new JCheckBox("Tomate");
		cbTomate.setBounds(29, 45, 97, 23);
		contentPane.add(cbTomate);
		
		JCheckBox cbPicles = new JCheckBox("Picles");
		cbPicles.setBounds(29, 81, 97, 23);
		contentPane.add(cbPicles);
		
		JCheckBox cbErvilha = new JCheckBox("Ervilha");
		cbErvilha.setBounds(29, 120, 97, 23);
		contentPane.add(cbErvilha);
		
		JCheckBox cbMilho = new JCheckBox("Milho");
		cbMilho.setBounds(29, 157, 97, 23);
		contentPane.add(cbMilho);
		
		JLabel lblNewLabel_2 = new JLabel("Carnes:");
		lblNewLabel_2.setBounds(218, 49, 46, 14);
		contentPane.add(lblNewLabel_2);
		
		// Criar o JComboBox e adicionar as opções de carnes
		JComboBox cbCarnes = new JComboBox();
		cbCarnes.setBounds(273, 45, 104, 22);
		cbCarnes.addItem("1 Carne");
		cbCarnes.addItem("2 Carnes");
		cbCarnes.addItem("3 Carnes");
		contentPane.add(cbCarnes);
		
		JLabel lblNewLabel_3 = new JLabel("Queijo:");
		lblNewLabel_3.setBounds(218, 104, 46, 14);
		contentPane.add(lblNewLabel_3);
		
		JRadioButton rbSim = new JRadioButton("Sim");
		rbSim.setBounds(268, 100, 64, 23);
		contentPane.add(rbSim);
		
		JRadioButton rbNao = new JRadioButton("Não");
		rbNao.setBounds(334, 100, 53, 23);
		contentPane.add(rbNao);
		
		JButton btFinalizar = new JButton("Finalizar");
		btFinalizar.setBounds(177, 206, 89, 23);
		contentPane.add(btFinalizar);
	}
}
