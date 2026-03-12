package vistas;

import logica.Operario;
import logica.Procesos;
import datos.ModeloDatos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistroOperarioGUI extends JFrame implements ActionListener {

    private JTextField txtDocumento, txtNombre, txtSueldo, txtAntiguedad;
    private JLabel lblSueldoNuevo, lblAumento, lblMensaje;
    private JButton btnRegistrar, btnConsultar, btnCancelar, btnListar;

    private Procesos procesos = new Procesos();
    private ModeloDatos modelo = new ModeloDatos();

    public RegistroOperarioGUI() {
        setTitle("Sistema de Operarios - Talento Humano");
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(10, 2, 10, 15));
        ((JPanel) getContentPane()).setBorder(
        	    BorderFactory.createEmptyBorder(15, 20, 15, 20)
        	);

        add(new JLabel("Documento:")); txtDocumento = new JTextField(); add(txtDocumento);
        add(new JLabel("Nombre:")); txtNombre = new JTextField(); add(txtNombre);
        add(new JLabel("Sueldo:")); txtSueldo = new JTextField(); add(txtSueldo);
        add(new JLabel("Antigüedad (años):")); txtAntiguedad = new JTextField(); add(txtAntiguedad);

        add(new JLabel("Sueldo Nuevo:")); lblSueldoNuevo = new JLabel("---"); add(lblSueldoNuevo);
        add(new JLabel("Aumento:")); lblAumento = new JLabel("---"); add(lblAumento);
        add(new JLabel("Mensaje:")); lblMensaje = new JLabel(""); add(lblMensaje);

        btnRegistrar = new JButton("Registrar"); btnRegistrar.addActionListener(this); add(btnRegistrar);
        btnConsultar = new JButton("Consultar"); btnConsultar.addActionListener(this); add(btnConsultar);
        btnListar = new JButton("Listar"); btnListar.addActionListener(this); add(btnListar);
        btnCancelar = new JButton("Cancelar"); btnCancelar.addActionListener(this); add(btnCancelar);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegistrar) {
            registrarOperario();
        } else if (e.getSource() == btnConsultar) {
            consultarOperario();
        } else if (e.getSource() == btnListar) {
            modelo.listarTodos();
            lblMensaje.setText("Lista impresa en consola");
        } else if (e.getSource() == btnCancelar) {
            limpiar();
        }
    }

    private void registrarOperario() {
        try {
            String doc = txtDocumento.getText();
            String nombre = txtNombre.getText();
            double sueldo = Double.parseDouble(txtSueldo.getText());
            int antiguedad = Integer.parseInt(txtAntiguedad.getText());

            Operario op = new Operario(doc, nombre, sueldo, antiguedad);
            procesos.calcularSueldoNuevo(op);

            lblSueldoNuevo.setText(op.getSueldoNuevo() + "");
            lblAumento.setText(op.getAumento() + "");

            String resultado = modelo.registrar(op);
            if (resultado.equals("Si")) {
                lblMensaje.setText("✅ Operario registrado");
                JOptionPane.showMessageDialog(this, "Registrado con éxito");
            } else {
                lblMensaje.setText("⚠️ Ya existe ese documento");
                JOptionPane.showMessageDialog(this, "El operario ya está registrado");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verifica que sueldo y antigüedad sean números");
        }
    }

    private void consultarOperario() {
        String doc = txtDocumento.getText();
        Operario op = modelo.consultar(doc);
        if (op != null) {
            txtNombre.setText(op.getNombre());
            txtSueldo.setText(op.getSueldo() + "");
            txtAntiguedad.setText(op.getAntiguedad() + "");
            lblSueldoNuevo.setText(op.getSueldoNuevo() + "");
            lblAumento.setText(op.getAumento() + "");
            lblMensaje.setText("Operario encontrado");
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró el operario");
        }
    }

    private void limpiar() {
        txtDocumento.setText("");
        txtNombre.setText("");
        txtSueldo.setText("");
        txtAntiguedad.setText("");
        lblSueldoNuevo.setText("---");
        lblAumento.setText("---");
        lblMensaje.setText("");
    }
}