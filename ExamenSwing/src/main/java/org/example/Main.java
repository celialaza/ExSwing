package org.example;

import org.example.UI.VentanaPrincipal;

import javax.swing.*;

/*
    * Clase principal que inicia la aplicación Swing.
    * Crea y muestra la ventana principal de la aplicación.
    * Uso de SwingUtilities.invokeLater para asegurar que la interfaz gráfica
    * se crea en el hilo de despacho de eventos de Swing.
    * @author Celia Laza

 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()-> {
            VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
            ventanaPrincipal.setVisible(true);
        });
        }
    }

