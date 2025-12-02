import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Tela01 extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField tfUsuario;
    private JPasswordField tfSenha;

    // Credenciais
    private String usuario = "prancha";
    private String senha = "luiz";

    private String admin = "luiz";
    private String senhadm = "prancha";

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Tela01 frame = new Tela01();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Tela01() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 332, 331);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblUsuario = new JLabel("Usuário");
        lblUsuario.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblUsuario.setBounds(30, 40, 80, 25);
        contentPane.add(lblUsuario);

        tfUsuario = new JTextField();
        tfUsuario.setBounds(120, 45, 150, 20);
        contentPane.add(tfUsuario);
        tfUsuario.setColumns(10);

        JLabel lblSenha = new JLabel("Senha");
        lblSenha.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblSenha.setBounds(30, 110, 80, 25);
        contentPane.add(lblSenha);

        tfSenha = new JPasswordField();
        tfSenha.setBounds(120, 115, 150, 20);
        contentPane.add(tfSenha);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String user = tfUsuario.getText();
                String pass = new String(tfSenha.getPassword());

                if (user.equals(usuario) && pass.equals(senha)) {
                    JOptionPane.showMessageDialog(null, "Login de Usuário realizado!");
                    // abrir tela usuario
                    Tela05 tela5 = new Tela05();
                    tela5.setVisible(true);
                    dispose();
                } 
                else if (user.equals(admin) && pass.equals(senhadm)) {
                    JOptionPane.showMessageDialog(null, "Login de Administrador realizado!");

                    // ABRIR PRÓXIMA TELA
                    Tela02 tela2 = new Tela02();
                    tela2.setVisible(true);
                    dispose(); // Fecha a tela de login
                }
                else {
                    JOptionPane.showMessageDialog(null, "Acesso negado!");
                }

                tfUsuario.setText("");
                tfSenha.setText("");
            }
        });
        btnEntrar.setBounds(120, 180, 100, 30);
        contentPane.add(btnEntrar);
    }
}
