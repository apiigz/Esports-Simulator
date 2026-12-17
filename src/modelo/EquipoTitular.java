/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author pazga
 */

public class EquipoTitular extends Equipo implements Clasificable {
    private static final double CUOTA_POR_INTEGRANTE = 4000.0;
    private String ligaOrigen;
    private int puntosOficiales;

    public EquipoTitular(String id, String nombreEquipo, String juego, String nombreCapitan,
                         int cantidadIntegrantes, EstadoInscripcion estado, int puntajeBase,
                         String ligaOrigen, int puntosOficiales) {
        super(id, nombreEquipo, juego, nombreCapitan, cantidadIntegrantes, estado, puntajeBase);
        setLigaOrigen(ligaOrigen);
        setPuntosOficiales(puntosOficiales);
    }

    @Override
    public double calcularCuotaInscripcion() {
        return (CUOTA_POR_INTEGRANTE * cantidadIntegrantes) * estado.getMultiplicadorCosto();
    }

    @Override
    public int calcularPuntajeRanking() {
        return puntajeBase + puntosOficiales;
    }

    @Override
    public String getTipoCodigo() {
        return "TITULAR";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Cap: " + nombreCapitan + " (" + cantidadIntegrantes + " jug.) | Liga: " + ligaOrigen + " | Pts: " + puntosOficiales;
    }

    @Override
    public String aLineaArchivo() {
        return super.aLineaArchivo() + ";" + ligaOrigen + ";" + puntosOficiales;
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

    public String getLigaOrigen() {
        return ligaOrigen;
    }

    public final void setLigaOrigen(String ligaOrigen) {
        if (ligaOrigen == null || ligaOrigen.trim().isEmpty() || ligaOrigen.contains(";")) {
            throw new IllegalArgumentException("La liga de origen es obligatoria.");
        }
        this.ligaOrigen = ligaOrigen.trim();
    }

    public final void setPuntosOficiales(int puntosOficiales) {
        if (puntosOficiales < 0) {
            throw new IllegalArgumentException("Los puntos oficiales no pueden ser negativos.");
        }
        this.puntosOficiales = puntosOficiales;
    }
}
