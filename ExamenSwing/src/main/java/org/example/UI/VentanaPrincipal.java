package org.example.UI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.logging.Logger;

/*
    * Clase que representa la ventana principal de la aplicación de gestión de contactos.
    * Permite visualizar los contactos almacenados y añadir nuevos contactos mediante un formulario.
    * @autor Celia Laza
 */
public class VentanaPrincipal extends JFrame {

    // Configuración del logger para registrar eventos y acciones en la aplicación
    Logger logger = Logger.getLogger(VentanaPrincipal.class.getName());

        private JTextArea ta;
        private JPanel panel1;
    private JButton btnAñadir;
    private JLabel lblautor;

    public VentanaPrincipal() {
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setTitle("Gestor de Contactos");
            setSize(550,500);
            setLocationRelativeTo(null);
            setContentPane(panel1);
            cargarDatos();
            ta.setEditable(false);


            btnAñadir.setText("Añadir Contacto");
            lblautor.setText("Autor: Celia Laza");


            btnAñadir.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    logger.info("Pulsado el botón Añadir Contacto");
                    VentanaFormulario ventanaFormulario = new VentanaFormulario(VentanaPrincipal.this,true);
                    ventanaFormulario.setVisible(true);
                    String Correo=ventanaFormulario.getCorreoguardado();
                    String Pais=ventanaFormulario.getPaísguardado();
                    String Plataforma=ventanaFormulario.getPlataformaguardado();

                    // Validación de campos vacíos
                    if (Correo.isEmpty() || Pais.isEmpty() || Plataforma.isEmpty()) {
                        logger.info("Error de validación: campos vacíos");
                        JOptionPane.showMessageDialog(
                                VentanaPrincipal.this,
                                "Debes rellenar todos los campos.",
                                "Error de validación",
                                JOptionPane.ERROR_MESSAGE
                        );
                    } else {
                        logger.info("Contacto añadido: " + Correo + ", " + Pais + ", " + Plataforma);
                        String linea = "Correo: " + Correo + " País: " + Pais + " Plataforma: " + Plataforma;
                        escribirArchivo(linea);
                        actualizarVisor(linea);
                    }
                }
            });
        }
    private void escribirArchivo(String linea){

        logger.info("Escribiendo en el archivo: " + linea);
        try(BufferedWriter bw=new BufferedWriter(new FileWriter("Contactos.txt",true))){
            bw.write(linea);
            bw.newLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private  void cargarDatos(){
        logger.info("Iniciando la aplicacion...");
        try(
                BufferedReader br=new BufferedReader(new FileReader("Contactos.txt"))){
            String linea;

            while((linea = br.readLine()) != null) {
               actualizarVisor(linea);
            }

        } catch (FileNotFoundException e) {
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private  void actualizarVisor(String linea){
        ta.append(linea+"\n");

    }
}

