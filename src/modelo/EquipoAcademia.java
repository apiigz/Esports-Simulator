/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author pazga
 */

public class EquipoAcademia extends Equipo implements Clasificable {
    private static final double CUOTA_POR_INTEGRANTE = 4000.0;
    private static final double DESCUENTO_CANTERA = 0.70; // 30% de descuento
    private int edadPromedio;
    private int puntosOficiales;

    public EquipoAcademia(String id, String nombreEquipo, String juego, String nombreCapitan,
                          int cantidadIntegrantes, EstadoInscripcion estado, int puntajeBase,
                          int edadPromedio, int puntosOficiales) {
        super(id, nombreEquipo, juego, nombreCapitan, cantidadIntegrantes, estado, puntajeBase);
        setEdadPromedio(edadPromedio);
        setPuntosOficiales(puntosOficiales);
    }

    @Override
    public double calcularCuotaInscripcion() {
        return (CUOTA_POR_INTEGRANTE * cantidadIntegrantes * DESCUENTO_CANTERA) * estado.getMultiplicadorCosto();
    }

    @Override
    public int calcularPuntajeRanking() {
        return puntajeBase + puntosOficiales;
    }

    @Override
    public String getTipoCodigo() {
        return "ACADEMIA";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Cap: " + nombreCapitan + " (" + cantidadIntegrantes + " jug.) | Edad prom: " + edadPromedio + " años | Pts: " + puntosOficiales;
    }

    @Override
    public String aLineaArchivo() {
        return super.aLineaArchivo() + ";" + edadPromedio + ";" + puntosOficiales;
    }

    @Override
    public void sumarPuntosOficiales(int puntos) {
        if (puntos > 0) {
            this.puntosOficiales += puntos;
        }
    }

    @Override
    public int getPuntosOficiales() {
        return puntosOficiales;
    }
    
    @Override
    public void resetearPuntosOficiales() {
        this.puntosOficiales = 0;
    }

    public int getEdadPromedio() {
        return edadPromedio;
    }

    public final void setEdadPromedio(int edadPromedio) {
        if (edadPromedio < 14 || edadPromedio > 21) {
            throw new IllegalArgumentException("La edad promedio de Academia debe estar entre 14 y 21 años.");
        }
        this.edadPromedio = edadPromedio;
    }

    public final void setPuntosOficiales(int puntosOficiales) {
        if (puntosOficiales < 0) {
            throw new IllegalArgumentException("Los puntos oficiales no pueden ser negativos.");
        }
        this.puntosOficiales = puntosOficiales;
    }
}
