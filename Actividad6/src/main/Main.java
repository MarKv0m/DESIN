package main;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;

public class Main extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textinttar;
    private DefaultListModel<String> modelo;
    private JList<String> list;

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

    public Main() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 330);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitulo = new JLabel("Gestor De Tareas");
        lblTitulo.setBounds(180, 11, 150, 28);
        lblTitulo.setFont(new Font("Verdana", Font.PLAIN, 16));
        contentPane.add(lblTitulo);

        textinttar = new JTextField();
        textinttar.setBounds(10, 50, 350, 34);
        contentPane.add(textinttar);
        textinttar.setColumns(10);

        JButton btnAñadir = new JButton("Añadir");
        btnAñadir.setBounds(370, 50, 100, 34);
        contentPane.add(btnAñadir);

        modelo = new DefaultListModel<>();
        list = new JList<>(modelo);
        list.setBounds(10, 95, 460, 160);
        contentPane.add(list);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(10, 260, 100, 23);
        contentPane.add(btnEliminar);

        JButton btnSalir = new JButton("Salir");
        btnSalir.setBounds(370, 260, 100, 23);
        contentPane.add(btnSalir);

        btnAñadir.addActionListener(e -> {
            String tarea = textinttar.getText().trim();
            if (!tarea.isEmpty()) {
                modelo.addElement(tarea);
                textinttar.setText("");
            }
        });

        btnEliminar.addActionListener(e -> {
            int index = list.getSelectedIndex();
            if (index != -1) { 
                modelo.remove(index);
            }
        });

        btnSalir.addActionListener(e -> {
            System.exit(0);
        });
    }
}
