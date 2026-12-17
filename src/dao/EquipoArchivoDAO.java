/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author pazga
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import modelo.Equipo;
import modelo.EquipoFactory;

public class EquipoArchivoDAO implements IEquipoDAO {

    private final String rutaArchivo;

    public EquipoArchivoDAO(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public List<Equipo> cargarEquipos() {
        List<Equipo> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo);

        // Si el archivo aún no existe (primer arranque), devolvemos lista vacía
        if (!archivo.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    Equipo eq = EquipoFactory.crearDesdeLinea(linea);
                    lista.add(eq);
                }
            }
            return lista;

        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error al leer equipos desde archivo: " + e.getMessage());
            return null;
        }
    }

    @Override
    public boolean guardarEquipos(List<Equipo> equipos) {
        if (equipos == null) {
            return false;
        }

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(rutaArchivo, false), StandardCharsets.UTF_8))) {

            for (Equipo eq : equipos) {
                bw.write(eq.aLineaArchivo());
                bw.newLine();
            }
            return true;

        } catch (IOException e) {
            System.err.println("Error al guardar equipos en archivo: " + e.getMessage());
            return false;
        }
    }
}
