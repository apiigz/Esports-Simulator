/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author pazga
 */

public class EquipoFactory {

    public static Equipo crearDesdeLinea(String linea) {
        if (linea == null || linea.trim().isEmpty()) {
            throw new IllegalArgumentException("Línea vacía en archivo.");
        }

        String[] partes = linea.split(";");
        if (partes.length < 9) {
            throw new IllegalArgumentException("Formato de línea inválido: " + linea);
        }

        String tipo = partes[0].trim();
        String id = partes[1].trim();
        String nombreEquipo = partes[2].trim();
        String juego = partes[3].trim();
        String nombreCapitan = partes[4].trim();
        int cantidadIntegrantes = Integer.parseInt(partes[5].trim());
        EstadoInscripcion estado = EstadoInscripcion.valueOf(partes[6].trim());
        int puntajeBase = Integer.parseInt(partes[7].trim());

        switch (tipo) {
            case "TITULAR":
                if (partes.length < 10) {
                    throw new IllegalArgumentException("Faltan datos de EquipoTitular en: " + linea);
                }
                String liga = partes[8].trim();
                int ptsTit = Integer.parseInt(partes[9].trim());
                return new EquipoTitular(id, nombreEquipo, juego, nombreCapitan, cantidadIntegrantes, estado, puntajeBase, liga, ptsTit);

            case "ACADEMIA":
                if (partes.length < 10) {
                    throw new IllegalArgumentException("Faltan datos de EquipoAcademia en: " + linea);
                }
                int edad = Integer.parseInt(partes[8].trim());
                int ptsAcad = Integer.parseInt(partes[9].trim());
                return new EquipoAcademia(id, nombreEquipo, juego, nombreCapitan, cantidadIntegrantes, estado, puntajeBase, edad, ptsAcad);

            case "EXHIBICION":
                String sponsor = partes[8].trim();
                return new EquipoExhibicion(id, nombreEquipo, juego, nombreCapitan, cantidadIntegrantes, estado, puntajeBase, sponsor);

            default:
                throw new IllegalArgumentException("Tipo de equipo desconocido: " + tipo);
        }
    }
}
