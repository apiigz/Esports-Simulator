/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author pazga
 */

public class EquipoExhibicion extends Equipo {
    private String sponsorInvitacion;

    public EquipoExhibicion(String id, String nombreEquipo, String juego, String nombreCapitan,
                            int cantidadIntegrantes, EstadoInscripcion estado, int puntajeBase,
                            String sponsorInvitacion) {
        super(id, nombreEquipo, juego, nombreCapitan, cantidadIntegrantes, estado, puntajeBase);
        setSponsorInvitacion(sponsorInvitacion);
    }

    @Override
    public double calcularCuotaInscripcion() {
        return 0.0; // Exento de arancel por invitación de showmatch
    }

    @Override
    public int calcularPuntajeRanking() {
        return puntajeBase; // No acumula puntos de competencia oficial
    }

    @Override
    public String getTipoCodigo() {
        return "EXHIBICION";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Cap: " + nombreCapitan + " (" + cantidadIntegrantes + " jug.) | Invitado por: " + sponsorInvitacion;
    }

    @Override
    public String aLineaArchivo() {
        return super.aLineaArchivo() + ";" + sponsorInvitacion;
    }

    public String getSponsorInvitacion() {
        return sponsorInvitacion;
    }

    public final void setSponsorInvitacion(String sponsorInvitacion) {
        if (sponsorInvitacion == null || sponsorInvitacion.trim().isEmpty() || sponsorInvitacion.contains(";")) {
            throw new IllegalArgumentException("El sponsor o evento de invitación es obligatorio.");
        }
        this.sponsorInvitacion = sponsorInvitacion.trim();
    }
}
