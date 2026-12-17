/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package modelo;

/**
 *
 * @author pazga
 */

public enum EstadoInscripcion {
    PENDIENTE(true, 1.0, "Pendiente de pago"),
    CONFIRMADO(true, 1.0, "Confirmado"),
    SANCIONADO(false, 1.25, "Sancionado (+25% recargo)"),
    ELIMINADO(false, 0.0, "Eliminado");

    private final boolean habilitadoParaJugar;
    private final double multiplicadorCosto;
    private final String descripcion;

    private EstadoInscripcion(boolean habilitadoParaJugar, double multiplicadorCosto, String descripcion) {
        this.habilitadoParaJugar = habilitadoParaJugar;
        this.multiplicadorCosto = multiplicadorCosto;
        this.descripcion = descripcion;
    }

    public boolean isHabilitadoParaJugar() {
        return habilitadoParaJugar;
    }

    public double getMultiplicadorCosto() {
        return multiplicadorCosto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
