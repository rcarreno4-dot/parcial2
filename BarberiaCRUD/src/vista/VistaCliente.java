package vista;

import dao.ClienteDAO;
import modelo.cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VistaCliente extends JFrame {

    private JTextField txtCedula, txtNombre, txtTelefono, txtMetodoPago;
    private JTable tabla;
    private DefaultTableModel modelo;

    ClienteDAO dao = new ClienteDAO();

    public VistaCliente() {

        setTitle("CRUD Barbería - Clientes");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // Campos
        txtCedula = new JTextField(); txtCedula.setBounds(100, 20, 150, 20); add(txtCedula);
        txtNombre = new JTextField(); txtNombre.setBounds(100, 50, 150, 20); add(txtNombre);
        txtTelefono = new JTextField(); txtTelefono.setBounds(100, 80, 150, 20); add(txtTelefono);
        txtMetodoPago = new JTextField(); txtMetodoPago.setBounds(100, 110, 150, 20); add(txtMetodoPago);

        add(new JLabel("Cédula3:")).setBounds(20,20,80,20);
        add(new JLabel("Nombre3:")).setBounds(20,50,80,20);
        add(new JLabel("Teléfono3:")).setBounds(20,80,80,20);
        add(new JLabel("Pago3:")).setBounds(20,110,80,20);

        // Botones
        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnListar = new JButton("Listar");

        btnAgregar.setBounds(300,20,100,30);
        btnActualizar.setBounds(300,60,100,30);
        btnEliminar.setBounds(300,100,100,30);
        btnListar.setBounds(300,140,100,30);

        add(btnAgregar); add(btnActualizar); add(btnEliminar); add(btnListar);

        // Tabla
        modelo = new DefaultTableModel(new Object[]{"Cédula","Nombre","Teléfono","Pago"},0);
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla)).setBounds(20,180,540,150);

        // Eventos
        btnAgregar.addActionListener(e -> agregar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnListar.addActionListener(e -> listar());

        listar();
    }

    private void agregar() {
        try {
            cliente c = new cliente(
                    Integer.parseInt(txtCedula.getText()),
                    txtNombre.getText(),
                    txtTelefono.getText(),
                    txtMetodoPago.getText()
            );
            dao.insertar(c);
            listar();
            limpiar();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en datos");
        }
    }

    private void listar() {
        modelo.setRowCount(0);
        for (cliente c : dao.listar()) {
            modelo.addRow(new Object[]{
                    c.getCedula(),
                    c.getNombre(),
                    c.getTelefono(),
                    c.getMetodoPago()
            });
        }
    }

    private void actualizar() {
        try {
            cliente c = new cliente(
                    Integer.parseInt(txtCedula.getText()),
                    txtNombre.getText(),
                    txtTelefono.getText(),
                    txtMetodoPago.getText()
            );
            dao.actualizar(c);
            listar();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar");
        }
    }

    private void eliminar() {
        try {
            int cedula = Integer.parseInt(txtCedula.getText());
            dao.eliminar(cedula);
            listar();
            limpiar();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar");
        }
    }

    private void limpiar() {
        txtCedula.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtMetodoPago.setText("");
    }
}