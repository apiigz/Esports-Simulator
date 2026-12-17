/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author pazga
 */

import dao.IEquipoDAO;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import modelo.Clasificable;
import modelo.Equipo;
import modelo.EquipoAcademia;
import modelo.EquipoExhibicion;
import modelo.EquipoTitular;
import modelo.EstadoInscripcion;
import modelo.Torneo;
import vista.IVistaTorneo;

public class TorneoControlador {

    private final Torneo modelo;
    private final IEquipoDAO dao;
    private final IVistaTorneo vista;

    public TorneoControlador(Torneo modelo, IEquipoDAO dao, IVistaTorneo vista) {
        this.modelo = modelo;
        this.dao = dao;
        this.vista = vista;
    }

    public void inicializarDatos() {
        List<Equipo> cargados = dao.cargarEquipos();

        if (cargados == null) {
            vista.mostrarError("Ocurrió un error al leer 'equipos.txt'. Se iniciará con una lista vacía.");
            modelo.reemplazarLista(new ArrayList<>());
        } else if (!cargados.isEmpty()) {
            // El archivo existe en la raíz y tiene equipos guardados
            boolean continuarAnterior = vista.pedirConfirmacion(
                    "Se encontraron " + cargados.size() + " equipos guardados de una sesión anterior en 'equipos.txt'.\n"
                    + "¿Desea continuar con esos datos?\n\n"
                    + "• Sí: Carga los equipos guardados.\n"
                    + "• No: Vacía el archivo y comienza un torneo desde cero."
            );

            if (continuarAnterior) {
                modelo.reemplazarLista(cargados);
            } else {
                modelo.reemplazarLista(new ArrayList<>());
                dao.guardarEquipos(modelo.getListaEquipos()); // Vacía el equipos.txt
            }
        } else {
            // El archivo no existía o estaba vacío
            modelo.reemplazarLista(new ArrayList<>());
        }

        refrescarTodaLaVista();
    }

    public String obtenerPreviewSiguienteId(String juego) {
        return modelo.generarSiguienteId(juego);
    }

    // Alta polimórfica de Equipos con ID autoincremental por juego
    public void registrarEquipo(String tipoEquipo, String nombreEquipo, String juego,
                                String nombreCapitan, String integrantesStr, String puntajeBaseStr,
                                String datoEspecifico, boolean aceptoReglamento) {
        try {
            if (!aceptoReglamento) {
                vista.mostrarError("Debe aceptar el reglamento oficial del torneo para inscribir al equipo.");
                return;
            }

            if (contienePuntoYComa(nombreEquipo, juego, nombreCapitan, integrantesStr, puntajeBaseStr, datoEspecifico)) {
                vista.mostrarError("Ningún campo puede contener el carácter ';' (reservado para el archivo .txt).");
                return;
            }

            int cantidadIntegrantes;
            try {
                cantidadIntegrantes = Integer.parseInt(integrantesStr.trim());
            } catch (NumberFormatException e) {
                vista.mostrarError("La cantidad de integrantes debe ser un número entero válido.");
                return;
            }

            int puntajeBase;
            try {
                puntajeBase = Integer.parseInt(puntajeBaseStr.trim());
            } catch (NumberFormatException e) {
                vista.mostrarError("El puntaje base debe ser un número entero válido.");
                return;
            }

            String idGenerado = modelo.generarSiguienteId(juego);
            Equipo nuevo;

            switch (tipoEquipo) {
                case "TITULAR":
                    nuevo = new EquipoTitular(
                            idGenerado, nombreEquipo, juego, nombreCapitan,
                            cantidadIntegrantes, EstadoInscripcion.CONFIRMADO, puntajeBase,
                            datoEspecifico, 0
                    );
                    break;

                case "ACADEMIA":
                    int edadPromedio;
                    try {
                        edadPromedio = Integer.parseInt(datoEspecifico.trim());
                    } catch (NumberFormatException e) {
                        vista.mostrarError("La edad promedio del roster debe ser un número entero.");
                        return;
                    }
                    nuevo = new EquipoAcademia(
                            idGenerado, nombreEquipo, juego, nombreCapitan,
                            cantidadIntegrantes, EstadoInscripcion.CONFIRMADO, puntajeBase,
                            edadPromedio, 0
                    );
                    break;

                case "EXHIBICION":
                    nuevo = new EquipoExhibicion(
                            idGenerado, nombreEquipo, juego, nombreCapitan,
                            cantidadIntegrantes, EstadoInscripcion.PENDIENTE, puntajeBase,
                            datoEspecifico
                    );
                    break;

                default:
                    vista.mostrarError("Seleccione una categoría de equipo válida.");
                    return;
            }

            // Valida cupo por juego, unicidad de equipo en ese juego y estado habilitado
            modelo.agregarEquipo(nuevo);

            if (!dao.guardarEquipos(modelo.getListaEquipos())) {
                vista.mostrarError("Equipo registrado en memoria, pero ocurrió un error al guardar en el archivo .txt.");
            } else {
                vista.mostrarExito("¡Equipo '" + nuevo.getNombreEquipo() + "' inscripto en " + nuevo.getJuego() + "!\n"
                        + "• ID Asignado: " + nuevo.getId() + "\n"
                        + "• Cuota calculada: $" + String.format("%.2f", nuevo.calcularCuotaInscripcion()));
            }

            vista.limpiarFormularioAlta();
            refrescarTodaLaVista();
            vista.navegarA("CARD_INSCRIPTOS");

        } catch (IllegalArgumentException | IllegalStateException ex) {
            vista.mostrarError(ex.getMessage());
        }
    }

    public void filtrarTabla(String textoBusqueda, String juegoSeleccionado) {
        String query = (textoBusqueda == null) ? "" : textoBusqueda.trim().toLowerCase();
        String juegoFiltro = (juegoSeleccionado == null) ? "Todos los juegos" : juegoSeleccionado;

        List<Object[]> filasTabla = new ArrayList<>();
        for (Equipo eq : modelo.getListaEquipos()) {
            boolean coincideTexto = query.isEmpty()
                    || eq.getId().toLowerCase().contains(query)
                    || eq.getNombreEquipo().toLowerCase().contains(query)
                    || eq.getNombreCapitan().toLowerCase().contains(query);

            boolean coincideJuego = juegoFiltro.equalsIgnoreCase("Todos los juegos")
                    || eq.getJuego().equalsIgnoreCase(juegoFiltro);

            if (coincideTexto && coincideJuego) {
                filasTabla.add(new Object[]{
                    eq.getId(),
                    eq.getNombreEquipo(),
                    eq.getTipoCodigo(),
                    eq.getJuego(),
                    eq.getNombreCapitan() + " (" + eq.getCantidadIntegrantes() + ")",
                    eq.getEstado().getDescripcion(),
                    String.format("$ %.2f", eq.calcularCuotaInscripcion()),
                    eq.calcularPuntajeRanking()
                });
            }
        }
        vista.actualizarTablaInscriptos(filasTabla);
    }

    public void eliminarEquipo(String id) {
        if (id == null || id.isEmpty()) {
            vista.mostrarError("Seleccione un equipo de la tabla primero.");
            return;
        }
        Equipo eq = modelo.buscarPorId(id);
        if (eq == null) {
            vista.mostrarError("No se encontró el equipo seleccionado.");
            return;
        }

        boolean confirmado = vista.pedirConfirmacion(
                "¿Está seguro que desea eliminar definitivamente al equipo '" + eq.getNombreEquipo()
                + "' (" + eq.getId() + " - " + eq.getJuego() + ")?"
        );

        if (confirmado) {
            modelo.eliminarEquipo(id);
            if (!dao.guardarEquipos(modelo.getListaEquipos())) {
                vista.mostrarError("Eliminado de memoria, pero falló la actualización del archivo .txt.");
            } else {
                vista.mostrarExito("Equipo '" + eq.getNombreEquipo() + "' eliminado correctamente.");
            }
            refrescarTodaLaVista();
        }
    }

    public void sancionarEquipo(String id) {
        if (id == null || id.isEmpty()) {
            vista.mostrarError("Seleccione un equipo de la tabla primero.");
            return;
        }
        try {
            modelo.sancionarEquipo(id);
            dao.guardarEquipos(modelo.getListaEquipos());
            vista.mostrarExito("Equipo sancionado. Se aplicó recargo del 25% y quedó inhabilitado para competir.");
            refrescarTodaLaVista();
        } catch (IllegalArgumentException ex) {
            vista.mostrarError(ex.getMessage());
        }
    }

    public void sumarPuntos(String id, String puntosStr) {
        if (id == null || id.isEmpty()) {
            vista.mostrarError("Seleccione un equipo de la tabla primero.");
            return;
        }
        try {
            int puntos = Integer.parseInt(puntosStr.trim());
            if (puntos <= 0) {
                vista.mostrarError("Ingrese una cantidad de puntos mayor a cero.");
                return;
            }
            modelo.sumarPuntosAEquipo(id, puntos);
            dao.guardarEquipos(modelo.getListaEquipos());
            vista.mostrarExito("Se sumaron " + puntos + " puntos oficiales al equipo.");
            refrescarTodaLaVista();
        } catch (NumberFormatException e) {
            vista.mostrarError("Debe ingresar un número entero válido para los puntos.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            vista.mostrarError(ex.getMessage());
        }
    }

    // Simulación competitiva por juego (mínimo 3 equipos Clasificable por juego, +100 pts al ganador)
    private javax.swing.Timer timerSimulacion;

    public void simularFechaTorneo() {
        // Evitar doble clic si ya hay una simulación corriendo
        if (timerSimulacion != null && timerSimulacion.isRunning()) {
            return;
        }

        List<String> juegosActivos = modelo.obtenerJuegosAptosParaTorneo();
        if (juegosActivos.isEmpty()) {
            vista.mostrarError(
                "No se puede iniciar la simulación: ningún juego cuenta con al menos 3 equipos clasificables habilitados."
            );
            return;
        }

        vista.navegarA("CARD_INSCRIPTOS");
        LinkedHashMap<String, String> campeonesPorJuego = new LinkedHashMap<>();
        final int[] numeroFecha = {1};

        // Ejecutar Fecha 1 inmediatamente y luego cada 1000 ms (1 segundo)
        Runnable ejecutarPasoFecha = () -> {
            StringBuilder logFecha = new StringBuilder("Fecha #" + numeroFecha[0] + " en curso -> ");
            List<String> terminadosEnEstaFecha = new ArrayList<>();

            for (String juego : juegosActivos) {
                String campeon = modelo.avanzarUnaFechaEnJuego(juego, logFecha);
                if (campeon != null) {
                    campeonesPorJuego.put(juego, campeon);
                    terminadosEnEstaFecha.add(juego);
                }
            }

            juegosActivos.removeAll(terminadosEnEstaFecha);
            dao.guardarEquipos(modelo.getListaEquipos());
            refrescarTodaLaVista();

            if (!juegosActivos.isEmpty()) {
                vista.mostrarBannerSimulacion(logFecha.toString());
                numeroFecha[0]++;
            } else {
                // Todos los juegos válidos ya coronaron campeón: detener bucle y mostrar resumen final
                timerSimulacion.stop();
                vista.mostrarBannerSimulacion("");

                StringBuilder resumenFinal = new StringBuilder("¡TORNEO FINALIZADO! Cuadro de Campeones:\n\n");
                for (String juego : Torneo.JUEGOS_OFICIALES) {
                    if (campeonesPorJuego.containsKey(juego)) {
                        resumenFinal.append("• ").append(juego).append(": CAMPEÓN ")
                                    .append(campeonesPorJuego.get(juego)).append("\n");
                    } else {
                        resumenFinal.append("• ").append(juego).append(": Salteado (menos de 3 equipos clasificables)\n");
                    }
                }
                resumenFinal.append("\nTodos los equipos clasificables fueron reiniciados a 100 pts y estado CONFIRMADO.");
                vista.mostrarExito(resumenFinal.toString());
            }
        };

        timerSimulacion = new javax.swing.Timer(1000, e -> ejecutarPasoFecha.run());
        ejecutarPasoFecha.run(); // Arranca la Fecha 1 al instante
        if (!juegosActivos.isEmpty()) {
            timerSimulacion.start();
        }
    }

    public void cargarListaPorJuego(String juego) {
        List<Equipo> delJuego = new ArrayList<>();
        for (Equipo eq : modelo.getListaEquipos()) {
            if (eq.getJuego().equalsIgnoreCase(juego)) {
                delJuego.add(eq);
            }
        }
        int cuposUsados = modelo.contarInscriptosPorJuego(juego);
        vista.actualizarListaFichasJuego(juego, delJuego, cuposUsados);
    }

    public void seleccionarFichaEquipo(Equipo eq) {
        if (eq == null) {
            vista.limpiarDetalleFicha();
            return;
        }
        String estadoPlayoffs;
        if (eq instanceof Clasificable) {
            boolean clasifica = ((Clasificable) eq).clasificaAPlayoffs(modelo.getUmbralPlayoffs());
            estadoPlayoffs = clasifica
                    ? "CLASIFICA A PLAYOFFS (Supera " + modelo.getUmbralPlayoffs() + " pts)"
                    : "EN COMPETENCIA (Requiere " + modelo.getUmbralPlayoffs() + " pts para Playoffs)";
        } else {
            estadoPlayoffs = "EQUIPO DE EXHIBICIÓN (No suma puntos ni clasifica a Playoffs)";
        }

        vista.mostrarDetalleFicha(
                eq.getNombreEquipo(),
                eq.getId(),
                eq.getTipoCodigo(),
                eq.getJuego(),
                eq.getEstado().getDescripcion(),
                eq.getDetalleEspecifico(),
                String.format("$ %.2f", eq.calcularCuotaInscripcion()),
                eq.calcularPuntajeRanking(),
                estadoPlayoffs
        );
    }

    public void actualizarReporte(String tipoReporte) {
        LinkedHashMap<String, Integer> datos;
        String tituloGrafico;
        String prefijoValor;

        if ("RECAUDACION".equals(tipoReporte)) {
            datos = modelo.generarReporteRecaudacionPorJuego();
            tituloGrafico = "Recaudación Total por Juego ($)";
            prefijoValor = "$";
        } else {
            datos = modelo.generarReporteInscriptosPorJuego();
            tituloGrafico = "Cantidad de Equipos Inscriptos por Juego";
            prefijoValor = "";
        }

        int totalInscriptos = modelo.getListaEquipos().size();
        int totalClasificados = modelo.obtenerClasificadosPlayoffs().size();
        int recaudacionTotal = 0;
        for (int val : modelo.generarReporteRecaudacionPorJuego().values()) {
            recaudacionTotal += val;
        }

        vista.actualizarGraficoYResumen(datos, tituloGrafico, prefijoValor,
                totalInscriptos, recaudacionTotal, totalClasificados);
    }

    public void guardarManual() {
        if (dao.guardarEquipos(modelo.getListaEquipos())) {
            vista.mostrarExito("Datos guardados correctamente en el archivo.");
        } else {
            vista.mostrarError("Error al intentar guardar el archivo.");
        }
    }

    public void refrescarTodaLaVista() {
        filtrarTabla("", "Todos los juegos");
        cargarListaPorJuego(Torneo.JUEGOS_OFICIALES.get(0));
        actualizarReporte("INSCRIPTOS");
        vista.actualizarEstadoSidebar(
                modelo.getListaEquipos().size(),
                modelo.obtenerClasificadosPlayoffs().size(),
                modelo.getUmbralPlayoffs()
        );
    }

    private boolean contienePuntoYComa(String... textos) {
        for (String t : textos) {
            if (t != null && t.contains(";")) {
                return true;
            }
        }
        return false;
    }
}
