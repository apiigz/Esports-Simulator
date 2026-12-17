/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author pazga
 */

public abstract class Equipo {
    protected String id;
    protected String nombreEquipo;
    protected String juego;
    protected String nombreCapitan;
    protected int cantidadIntegrantes;
    protected EstadoInscripcion estado;
    protected int puntajeBase;

    public Equipo(String id, String nombreEquipo, String juego, String nombreCapitan,
                  int cantidadIntegrantes, EstadoInscripcion estado, int puntajeBase) {
        setId(id);
        setNombreEquipo(nombreEquipo);
        setJuego(juego);
        setNombreCapitan(nombreCapitan);
        setCantidadIntegrantes(cantidadIntegrantes);
        setEstado(estado);
        setPuntajeBase(puntajeBase);
    }

    // Métodos abstractos polimórficos
    public abstract double calcularCuotaInscripcion();
    public abstract int calcularPuntajeRanking();
    public abstract String getTipoCodigo(); // "TITULAR", "ACADEMIA", "EXHIBICION"
    public abstract String getDetalleEspecifico();

    // Base de serialización para archivo .txt separado por ';'
    public String aLineaArchivo() {
        return getTipoCodigo() + ";" + id + ";" + nombreEquipo + ";" + juego + ";"
                + nombreCapitan + ";" + cantidadIntegrantes + ";" + estado.name() + ";" + puntajeBase;
    }

    // Getters y Setters con validación estricta
    public String getId() {
        return id;
    }

    public final void setId(String id) {
        if (id == null || id.trim().isEmpty() || id.contains(";")) {
            throw new IllegalArgumentException("El ID del equipo es obligatorio y no puede contener ';'.");
        }
        this.id = id.trim();
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public final void setNombreEquipo(String nombreEquipo) {
        if (nombreEquipo == null || nombreEquipo.trim().isEmpty() || nombreEquipo.contains(";")) {
            throw new IllegalArgumentException("El nombre del equipo es obligatorio y no puede contener ';'.");
        }
        this.nombreEquipo = nombreEquipo.trim();
    }

    public String getJuego() {
        return juego;
    }

    public final void setJuego(String juego) {
        if (juego == null || juego.trim().isEmpty() || juego.contains(";")) {
            throw new IllegalArgumentException("Debe seleccionar un juego válido.");
        }
        this.juego = juego.trim();
    }

    public String getNombreCapitan() {
        return nombreCapitan;
    }

    public final void setNombreCapitan(String nombreCapitan) {
        if (nombreCapitan == null || nombreCapitan.trim().isEmpty() || nombreCapitan.contains(";")) {
            throw new IllegalArgumentException("El nombre del capitán es obligatorio y no puede contener ';'.");
        }
        this.nombreCapitan = nombreCapitan.trim();
    }

    public int getCantidadIntegrantes() {
        return cantidadIntegrantes;
    }

    public final void setCantidadIntegrantes(int cantidadIntegrantes) {
        if (cantidadIntegrantes < 2 || cantidadIntegrantes > 7) {
            throw new IllegalArgumentException("El equipo debe tener entre 2 y 7 integrantes.");
        }
        this.cantidadIntegrantes = cantidadIntegrantes;
    }

    public EstadoInscripcion getEstado() {
        return estado;
    }

    public final void setEstado(EstadoInscripcion estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado de inscripción no puede ser nulo.");
        }
        this.estado = estado;
    }

    public int getPuntajeBase() {
        return puntajeBase;
    }

    public final void setPuntajeBase(int puntajeBase) {
        if (puntajeBase < 0) {
            throw new IllegalArgumentException("El puntaje base no puede ser negativo.");
        }
        this.puntajeBase = puntajeBase;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nombreEquipo + " (" + getTipoCodigo() + ")";
    }
}
