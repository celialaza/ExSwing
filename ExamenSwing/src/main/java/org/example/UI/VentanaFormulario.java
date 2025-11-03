package org.example.UI;

import javax.swing.*;
import java.awt.event.*;
import java.util.logging.Logger;
/*
    * Clase que representa la ventana de formulario para añadir un nuevo usuario.
    * Permite al usuario ingresar su correo, país y plataforma.
    * @autor Celia Laza
 */

public class VentanaFormulario extends JDialog {
    Logger logger = Logger.getLogger(VentanaFormulario.class.getName());
    private JPanel contentPane;
    private JButton btnGuardar;
    private JButton btnCancelar;
    private JTextField tfCorreo;
    private JTextField tfPaís;
    private JTextField tfPlataforma;
    private JLabel lblCorreo;
    private JLabel lblPaís;
    private JLabel lblPlataforma;
    private JLabel lblTitulo;
    private String correoguardado=null;
    private String paísguardado=null;
    private String plataformaguardado=null;

    public VentanaFormulario(JFrame padre, boolean modal) {
        super(padre, modal);
        setSize(300,300);
        setContentPane(contentPane);
        setLocationRelativeTo(null);
        setModal(true);
        getRootPane().setDefaultButton(btnGuardar);
        setTitle("Añadir Usuario");


        lblCorreo.setText("Correo:");
        lblPaís.setText("País:");
        lblPlataforma.setText("Plataforma:");
        btnGuardar.setText("Guardar");
        btnCancelar.setText("Cancelar");
        lblTitulo.setText("Añadir Usuario");

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                logger.info("Pulsado el botón Guardar");
                correoguardado=tfCorreo.getText();
                paísguardado=tfPaís.getText();
                plataformaguardado=tfPlataforma.getText();
                dispose();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                logger.info("Pulsado el botón Cancelar");
                onCancel();
            }
        });

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                logger.info("Cerrando la ventana");
                onCancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
    }


    private void onCancel() {
        dispose();
    }

    public String getCorreoguardado() {
        return correoguardado;
    }

    public String getPaísguardado() {
        return paísguardado;
    }

    public String getPlataformaguardado() {
        return plataformaguardado;
    }
}
