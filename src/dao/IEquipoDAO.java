/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

/**
 *
 * @author pazga
 */

import java.util.List;
import modelo.Equipo;

public interface IEquipoDAO {
    /**
     * Lee los equipos persistidos y reconstruye sus subclases mediante EquipoFactory.
     * @return Lista de equipos cargados, o null si me ocurrió un error de Pipe, como me decía el Astiz, o formato.
     */
    List<Equipo> cargarEquipos();

    /**
     * Persiste la lista completa sobrescribiendo el archivo anterior.
     * @param equipos Lista actual de equipos del torneo.
     * @return true si se me guardó correctamente (claro está), false si ocurrió un error (no me pasó rlx).
     */
    boolean guardarEquipos(List<Equipo> equipos);
}
