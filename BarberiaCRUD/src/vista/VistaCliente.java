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

        // 🔥 Bloquear edición de cédula (recomendado)
        txtCedula.setEditable(false);

        add(new JLabel("Cédula:")).setBounds(20,20,80,20);
        add(new JLabel("Nombre:")).setBounds(20,50,80,20);
        add(new JLabel("Teléfono:")).setBounds(20,80,80,20);
        add(new JLabel("Pago:")).setBounds(20,110,80,20);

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
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20,180,540,150);
        add(scroll);

        // 🔥 EVENTO: cargar datos al hacer click en la tabla
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = tabla.getSelectedRow();

                txtCedula.setText(tabla.getValueAt(fila, 0).toString());
                txtNombre.setText(tabla.getValueAt(fila, 1).toString());
                txtTelefono.setText(tabla.getValueAt(fila, 2).toString());
                txtMetodoPago.setText(tabla.getValueAt(fila, 3).toString());
            }
        });

        // Eventos botones
        btnAgregar.addActionListener(e -> agregar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnListar.addActionListener(e -> listar());

        listar();
    }

    // 🔹 AGREGAR
    private void agregar() {
        try {
            cliente c = new cliente(
                    Integer.parseInt(txtCedula.getText()),
                    txtNombre.getText(),
                    txtTelefono.getText(),
                    txtMetodoPago.getText()
            );

            if (dao.insertar(c)) {
                JOptionPane.showMessageDialog(this, "Cliente agregado");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "Error al agregar");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en datos");
        }
    }

    // 🔹 LISTAR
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

    // 🔹 ACTUALIZAR
    private void actualizar() {
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente");
            return;
        }

        try {
            cliente c = new cliente(
                    Integer.parseInt(txtCedula.getText()),
                    txtNombre.getText(),
                    txtTelefono.getText(),
                    txtMetodoPago.getText()
            );

            if (dao.actualizar(c)) {
                JOptionPane.showMessageDialog(this, "Cliente actualizado");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo actualizar");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en datos");
        }
    }

    // 🔹 ELIMINAR
    private void eliminar() {
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente");
            return;
        }

        int cedula = Integer.parseInt(tabla.getValueAt(fila, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar cliente?", "Confirmar", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.eliminar(cedula)) {
                JOptionPane.showMessageDialog(this, "Cliente eliminado");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar");
            }
        }
    }

    // 🔹 LIMPIAR
    private void limpiar() {
        txtCedula.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtMetodoPago.setText("");
    }
}
