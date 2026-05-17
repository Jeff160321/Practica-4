package vista;
import javax.swing.*;
public class vista extends JFrame {
    public JTextArea txtArchivo;
    public JButton btnGuardar;
    public JButton btnBuscar;
    public JTextField txtER;
    public JTextField txtCantidad;
    public JList<String> lista;
    public DefaultListModel<String> modelo;

    public vista() {

        setTitle("Analizador Regex");
        setSize(900,700);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtArchivo = new JTextArea();
        JScrollPane sp1 = new JScrollPane(txtArchivo);

        sp1.setBounds(40,40,780,300);
        add(sp1);
        btnGuardar = new JButton("GUARDAR");
        btnGuardar.setBounds(670,360,150,35);
        add(btnGuardar);

        JLabel lblER = new JLabel("EXPRESION REGULAR");
        lblER.setBounds(40,440,180,30);
        add(lblER);
        txtER = new JTextField();
        txtER.setBounds(250,440,400,30);
        add(txtER);
        btnBuscar = new JButton("...");
        btnBuscar.setBounds(670,440,60,30);
        add(btnBuscar);
        JLabel lblCantidad =new JLabel("Numero de palabras encontradas");
        lblCantidad.setBounds(40,500,220,30);
        add(lblCantidad);
        txtCantidad = new JTextField();
        txtCantidad.setBounds(250,500,180,30);
        add(txtCantidad);
        JLabel lblLista = new JLabel("Listado de palabras:");
        lblLista.setBounds(40,560,180,30);
        add(lblLista);
        modelo = new DefaultListModel<>();
        lista = new JList<>(modelo);
        JScrollPane sp2 = new JScrollPane(lista);
        sp2.setBounds(250,560,350,70);
        add(sp2);
    }
}