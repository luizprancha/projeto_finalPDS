// Tela03.java (Modificada para usar o objeto Pedido em edição)
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;

public class Tela03 extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public Tela03() {
        
        // Pega a referência do pedido que foi clicado na Tela02
        Pedido pedido = Carrinho.pedidoEmEdicao;

        // Se o pedido for nulo (abertura errada), não abre a tela.
        if (pedido == null) {
             JOptionPane.showMessageDialog(null, "Nenhum lanche selecionado para edição.");
             dispose();
             return;
        }

        setTitle("Modificações lanche");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 680, 505);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        setLocationRelativeTo(null);

        // --- Componentes UI --- (Mantidos iguais)

        JLabel lblNewLabel = new JLabel("Com");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNewLabel.setBounds(229, 47, 46, 14);
        contentPane.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Adicionar");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNewLabel_1.setBounds(449, 47, 91, 14);
        contentPane.add(lblNewLabel_1);

        // CheckBoxes - Estado inicial lido do objeto Pedido
        JCheckBox cbTomate = new JCheckBox("Tomate", pedido.isTomate());
        cbTomate.setBounds(211, 85, 97, 23);
        contentPane.add(cbTomate);

        JCheckBox cbPicles = new JCheckBox("Picles", pedido.isPicles());
        cbPicles.setBounds(211, 139, 97, 23);
        contentPane.add(cbPicles);

        JCheckBox cbErvilha = new JCheckBox("Ervilha", pedido.isErvilha());
        cbErvilha.setBounds(211, 193, 97, 23);
        contentPane.add(cbErvilha);

        JCheckBox cbMilho = new JCheckBox("Milho", pedido.isMilho());
        cbMilho.setBounds(211, 246, 97, 23);
        contentPane.add(cbMilho);

        JCheckBox cbAlface = new JCheckBox("Alface", pedido.isAlface());
        cbAlface.setBounds(211, 299, 97, 23);
        contentPane.add(cbAlface);

        // ComboBox Carnes - Estado inicial lido e setado no ComboBox
        JLabel lblNewLabel_2 = new JLabel("Carnes:");
        lblNewLabel_2.setBounds(392, 85, 46, 14);
        contentPane.add(lblNewLabel_2);

        JComboBox<String> cbCarnes = new JComboBox<>();
        cbCarnes.setBounds(459, 81, 104, 22);
        cbCarnes.addItem("1 Carne");
        cbCarnes.addItem("2 Carnes");
        cbCarnes.addItem("3 Carnes");
        // Seta o item selecionado de acordo com o estado atual do Pedido
        cbCarnes.setSelectedItem(pedido.getQuantidadeCarneRaw()); 
        contentPane.add(cbCarnes);

        // Radio Buttons Queijo - Estado inicial lido do objeto Pedido
        JLabel lblNewLabel_3 = new JLabel("Queijo:");
        lblNewLabel_3.setBounds(392, 161, 46, 14);
        contentPane.add(lblNewLabel_3);

        JRadioButton rbSim = new JRadioButton("Sim");
        rbSim.setBounds(459, 157, 64, 23);
        contentPane.add(rbSim);

        JRadioButton rbNao = new JRadioButton("Não");
        rbNao.setBounds(538, 157, 53, 23);
        contentPane.add(rbNao);

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbSim);
        grupo.add(rbNao);
        
        // Seta o radio button de acordo com o estado do Pedido
        if (pedido.isComQueijo()) {
            rbSim.setSelected(true);
        } else {
            rbNao.setSelected(true);
        }


        JButton btFinalizar = new JButton("Finalizar");
        btFinalizar.setBounds(279, 415, 89, 23);
        contentPane.add(btFinalizar);

        // ✅ Ação FINALIZAR: SALVA OS DADOS DIRETAMENTE NO OBJETO PEDIDO
        btFinalizar.addActionListener(e -> {

            // Salva as seleções no objeto 'pedido'
            pedido.setTomate(cbTomate.isSelected());
            pedido.setPicles(cbPicles.isSelected());
            pedido.setErvilha(cbErvilha.isSelected());
            pedido.setMilho(cbMilho.isSelected());
            pedido.setAlface(cbAlface.isSelected());
           
            String carneSelecionada = (String) cbCarnes.getSelectedItem();
            pedido.setQuantidadeCarne(carneSelecionada);

            if (rbSim.isSelected()) {
                pedido.setQueijo("Com queijo");
            } else if (rbNao.isSelected()) {
                pedido.setQueijo("Sem queijo");
            } else {
                pedido.setQueijo("Não informado");
            }
            
            // Limpa a referência de edição para evitar modificações acidentais
            Carrinho.pedidoEmEdicao = null; 

            dispose(); // Fecha somente a Tela03
        });
    }
}