/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package vista;

/**
 *
 * @author pazga
 */

import java.util.LinkedHashMap;
import java.util.List;
import modelo.Equipo;

public interface IVistaTorneo {
    void mostrarError(String mensaje);
    void mostrarExito(String mensaje);
    boolean pedirConfirmacion(String mensaje);
    void navegarA(String nombreCard);
    void limpiarFormularioAlta();
    void actualizarTablaInscriptos(List<Object[]> filas);
    void actualizarListaFichasJuego(String juego, List<Equipo> equipos, int cuposUsados);
    void mostrarDetalleFicha(String nombreEquipo, String id, String tipo, String juego,
                             String estado, String detalleEspecifico, String cuota,
                             int puntajeRanking, String estadoPlayoffs);
    void limpiarDetalleFicha();
    void actualizarGraficoYResumen(LinkedHashMap<String, Integer> datos, String titulo,
                                   String prefijoValor, int totalInscriptos,
                                   int recaudacionTotal, int totalClasificados);
    void actualizarEstadoSidebar(int totalInscriptos, int clasificados, int umbralPlayoffs);
    void mostrarBannerSimulacion(String mensaje);
}