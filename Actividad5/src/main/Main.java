package main;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.SwingConstants;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txt_email;
	private JTextField txt_edad;
	private JTextField txt_tel;
	private JTextField txt_nombre;
	private JTextField txt_apellido;
	private JLabel lbl_error;
	
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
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
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txt_nombre = new JTextField();
		txt_nombre.setBounds(66, 11, 86, 20);
		contentPane.add(txt_nombre);
		txt_nombre.setColumns(10);
		
		txt_apellido = new JTextField();
		txt_apellido.setBounds(66, 42, 86, 20);
		contentPane.add(txt_apellido);
		txt_apellido.setColumns(10);
		
		txt_edad = new JTextField();
		txt_edad.setBounds(66, 73, 86, 20);
		contentPane.add(txt_edad);
		txt_edad.setColumns(10);
		
		txt_tel = new JTextField();
		txt_tel.setBounds(66, 104, 86, 20);
		contentPane.add(txt_tel);
		txt_tel.setColumns(10);
		
		txt_email = new JTextField();
		txt_email.setBounds(66, 135, 86, 20);
		contentPane.add(txt_email);
		txt_email.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Nombre");
		lblNewLabel.setBounds(10, 14, 46, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Apellidos");
		lblNewLabel_1.setBounds(10, 45, 46, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Edad");
		lblNewLabel_2.setBounds(10, 76, 46, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Telefono");
		lblNewLabel_3.setBounds(10, 107, 46, 14);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Email");
		lblNewLabel_4.setBounds(10, 138, 46, 14);
		contentPane.add(lblNewLabel_4);
		
		JButton btn_enviar = new JButton("Enviar");
		btn_enviar.setBounds(20, 166, 89, 23);
		contentPane.add(btn_enviar);
		lbl_error = new JLabel("No se pueden añadir más de 5 alumnos");
		lbl_error.setBounds(20, 200, 300, 20);
		lbl_error.setVisible(false);
		contentPane.add(lbl_error);
		btn_enviar.addActionListener(e -> {

		    if (Prinicpal.indice >= 5) {
		        lbl_error.setVisible(true);
		        return;
		    }

		    try {
		        String nombre = txt_nombre.getText();
		        String apellido = txt_apellido.getText();
		        int edad = Integer.parseInt(txt_edad.getText());
		        String tel = txt_tel.getText();
		        String email = txt_email.getText();

		        Alumno a = new Alumno(nombre, apellido, email, edad, tel);

		        Prinicpal.alumnos[Prinicpal.indice] = a;
		        Prinicpal.indice++;

		        lbl_error.setVisible(false);

		        if (a.MayorDeEdad()) {
		            JOptionPane.showMessageDialog(null, "Alumno añadido (MAYOR de edad).");
		        } else {
		            JOptionPane.showMessageDialog(null, "Alumno añadido (MENOR de edad).");
		        }

		    } catch (Exception ex) {
		        JOptionPane.showMessageDialog(null, "Error: datos incorrectos");
		    }

		});

	}
}
