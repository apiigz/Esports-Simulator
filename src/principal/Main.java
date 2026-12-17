/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author pazga
 */

import controlador.TorneoControlador;
import dao.EquipoArchivoDAO;
import dao.IEquipoDAO;
import javax.swing.SwingUtilities;
import modelo.Torneo;
import vista.VentanaPrincipal;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            IEquipoDAO dao = new EquipoArchivoDAO("equipos.txt");
            Torneo modelo = new Torneo("Torneo Nacional Esports 2026", 8, 200);
            VentanaPrincipal vista = new VentanaPrincipal();
            TorneoControlador controlador = new TorneoControlador(modelo, dao, vista);

            vista.setControlador(controlador);
            vista.setVisible(true);
            controlador.inicializarDatos();
            vista.setVisible(true);
        });
    }
}