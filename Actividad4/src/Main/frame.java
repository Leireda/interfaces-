package Main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.Random;
import java.awt.event.ActionEvent;
import javax.swing.JToggleButton;
import javax.swing.JTextArea;
import java.awt.FlowLayout;

public class frame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton redimensionar;
	private JButton cambiarFondo;
	private JToggleButton tamañoOriginal;
	private JTextArea textArea;
	private Dimension original; 

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frame frame = new frame();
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
	public frame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		original = getSize(); 
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		contentPane.add(getCambiarFondo());
		contentPane.add(getTextArea());
		contentPane.add(getRedimensionar());
		contentPane.add(getTamañoOriginal());

	}
	private JButton getRedimensionar() {
		if (redimensionar == null) {
			redimensionar = new JButton("botonRedimensionarVentana");
			redimensionar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					setSize(600, 400); 
				
				}
			});
		}
		return redimensionar;
	}
	private JButton getCambiarFondo() {
		if (cambiarFondo == null) {
			cambiarFondo = new JButton("botonColorFondo");
			cambiarFondo.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					contentPane.setBackground(new Color(new Random().nextInt(0,255), new Random().nextInt(0,255), new Random().nextInt(0,255) ));
				}
			});
		}
		return cambiarFondo;
	}
	private JToggleButton getTamañoOriginal() {
		if (tamañoOriginal == null) {
			tamañoOriginal = new JToggleButton("botonRestaurarTamaño");
			tamañoOriginal.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					setSize(original);
				}
			});
			
		}
		return tamañoOriginal;
	}
	private JTextArea getTextArea() {
		if (textArea == null) {
			textArea = new JTextArea();
		}
		return textArea;
	}
}
