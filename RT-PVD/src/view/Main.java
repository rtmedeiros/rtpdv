package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.formdev.flatlaf.FlatLightLaf;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lbldata;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {

		// Uso da biblioteca FlatLaf (Swing moderno)
		FlatLightLaf.setup();

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main frame = new Main();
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
	public Main() {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setBounds(0, 27, 210, 496);
		panel.setBackground(new Color(0, 0, 0));
		contentPane.add(panel);
		panel.setLayout(null);

		// ==============================
		// BOTÃO FORNECEDORES
		// ==============================

		JButton btnfornecedores = new JButton("Fornecedores");

		btnfornecedores.setBackground(new Color(0, 0, 64));

		btnfornecedores.setBounds(10, 97, 153, 41);

		btnfornecedores.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});

		btnfornecedores.setIcon(
				new ImageIcon(Main.class.getResource("/img/fornecedor.png"))
		);

		btnfornecedores.setForeground(new Color(255, 255, 0));

		panel.add(btnfornecedores);

		// ==============================
		// BOTÃO RT-PVD
		// ==============================

		JButton btnRTpdv = new JButton("RT-PVD");

		btnRTpdv.setBackground(new Color(0, 0, 0));

		btnRTpdv.setIcon(
				new ImageIcon(Main.class.getResource("/img/tshirt.png"))
		);

		btnRTpdv.setBounds(10, 11, 180, 62);

		btnRTpdv.setForeground(new Color(255, 255, 0));

		btnRTpdv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});

		panel.add(btnRTpdv);

		// ==============================
		// BOTÃO PDV
		// ==============================

		JButton btnpdv = new JButton("PDV");

		btnpdv.setIcon(
				new ImageIcon(Main.class.getResource("/img/printer.png"))
		);

		btnpdv.setBackground(new Color(0, 0, 64));

		btnpdv.setForeground(new Color(255, 255, 0));

		btnpdv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});

		btnpdv.setBounds(10, 219, 153, 40);

		panel.add(btnpdv);

		// ==============================
		// BOTÃO VENDAS
		// ==============================

		JButton btnvendas = new JButton("Vendas");

		btnvendas.setIcon(
				new ImageIcon(Main.class.getResource("/img/money.png"))
		);

		btnvendas.setBackground(new Color(0, 0, 64));

		btnvendas.setForeground(new Color(255, 255, 0));

		btnvendas.setBounds(10, 272, 153, 41);

		panel.add(btnvendas);

		// ==============================
		// BOTÃO PRODUTOS
		// ==============================

		JButton btnprodutos = new JButton("Produtos");

		btnprodutos.setIcon(
				new ImageIcon(Main.class.getResource("/img/cube.png"))
		);

		btnprodutos.setForeground(new Color(255, 255, 0));

		btnprodutos.setBackground(new Color(0, 0, 64));

		btnprodutos.setBounds(10, 158, 153, 40);

		panel.add(btnprodutos);

		// ==============================
		// BOTÃO SAIR
		// ==============================

		JButton btnsair = new JButton("SAIR");

		btnsair.setIcon(
				new ImageIcon(Main.class.getResource("/img/door.png"))
		);

		btnsair.setBackground(new Color(0, 0, 64));

		btnsair.setForeground(new Color(255, 255, 0));

		btnsair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int resposta = JOptionPane.showConfirmDialog(null,"Deseja realmente Sair do Sistema?","Confirmar Saída",
						JOptionPane.YES_NO_OPTION);
			//apoio ao entendimento da logica
				System.out.println(resposta);
				if (resposta == 0) {
				System.exit(0);}// encerra o sistema
			}
		});

		btnsair.setBounds(10, 336, 153, 51);

		panel.add(btnsair);
		
		JButton btnsobre = new JButton("Sobre");
		btnsobre.addActionListener(new ActionListener() {
			// Ativar a tela sobre
			public void actionPerformed(ActionEvent e) {
				Sobre sobre = new Sobre();
				sobre.setVisible(true);
			}
		});
		btnsobre.setBackground(new Color(0, 0, 64));
		btnsobre.setForeground(new Color(255, 255, 0));
		btnsobre.setBounds(10, 408, 158, 55);
		panel.add(btnsobre);

		// ==============================
		// LABEL
		// ==============================

		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setBounds(0, 514, 784, 47);

		lblNewLabel.setBackground(new Color(192, 192, 192));

		contentPane.add(lblNewLabel);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBounds(228, 103, 141, 115);
		panel_3.setBackground(new Color(0, 0, 64));
		contentPane.add(panel_3);
		
		JPanel panel_3_1 = new JPanel();
		panel_3_1.setBounds(425, 103, 141, 115);
		panel_3_1.setBackground(new Color(0, 0, 64));
		contentPane.add(panel_3_1);
		
		JPanel panel_3_2 = new JPanel();
		panel_3_2.setBounds(619, 103, 141, 115);
		panel_3_2.setBackground(new Color(0, 0, 64));
		contentPane.add(panel_3_2);
		
		JPanel panel_3_3 = new JPanel();
		panel_3_3.setBounds(228, 244, 141, 115);
		panel_3_3.setBackground(new Color(0, 0, 64));
		contentPane.add(panel_3_3);
		
		JPanel panel_3_4 = new JPanel();
		panel_3_4.setBounds(425, 244, 141, 115);
		panel_3_4.setBackground(new Color(0, 0, 64));
		contentPane.add(panel_3_4);
		
		JPanel panel_3_5 = new JPanel();
		panel_3_5.setBounds(619, 244, 141, 115);
		panel_3_5.setBackground(new Color(0, 0, 64));
		contentPane.add(panel_3_5);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(214, 388, 546, 136);
		panel_1.setBackground(new Color(0, 0, 64));
		contentPane.add(panel_1);
		
		lbldata = new JLabel("");
		lbldata.setBounds(684, 0, 100, 93);
		contentPane.add(lbldata);
		
		atualizarData();
	}
	
	// Função (método) para atualizar data do sistema
		private void atualizarData() {
			//Obtem a data do sistema operacional
			LocalDate hoje = LocalDate.now();
			// Formatar data dia/mes/ano(4 digitos)
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			// Alterar o texto de lblData
			lbldata.setText(hoje.format(formato));
		}
}