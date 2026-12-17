/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author pazga
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;

public class Torneo {
    public static final List<String> JUEGOS_OFICIALES = Arrays.asList(
            "League of Legends",
            "Valorant",
            "Counter-Strike 2",
            "Rocket League"
    );

    private String nombreTorneo;
    private int cupoMaximoPorJuego;
    private int umbralPlayoffs;
    private ArrayList<Equipo> listaEquipos;

    public Torneo(String nombreTorneo, int cupoMaximoPorJuego, int umbralPlayoffs) {
        this.nombreTorneo = nombreTorneo;
        this.cupoMaximoPorJuego = cupoMaximoPorJuego;
        this.umbralPlayoffs = umbralPlayoffs;
        this.listaEquipos = new ArrayList<>();
    }

    // Genera ID autoincremental por juego: "LOL-01", "VAL-01", "CS2-01", "RL-01"
    public String generarSiguienteId(String juego) {
        String prefijo = obtenerPrefijoJuego(juego);
        int maxNumero = 0;

        for (Equipo eq : listaEquipos) {
            if (eq.getId().toUpperCase().startsWith(prefijo + "-")) {
                String[] partes = eq.getId().split("-");
                if (partes.length == 2) {
                    try {
                        int num = Integer.parseInt(partes[1]);
                        if (num > maxNumero) {
                            maxNumero = num;
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
        }
        return String.format("%s-%02d", prefijo, maxNumero + 1);
    }

    private String obtenerPrefijoJuego(String juego) {
        if (juego == null) return "GEN";
        switch (juego.trim()) {
            case "League of Legends": return "LOL";
            case "Valorant":          return "VAL";
            case "Counter-Strike 2":  return "CS2";
            case "Rocket League":     return "RL";
            default:                  return "GEN";
        }
    }

    public void agregarEquipo(Equipo nuevo) {
        if (nuevo == null) {
            throw new IllegalArgumentException("El equipo no puede ser nulo.");
        }
        if (!nuevo.getEstado().isHabilitadoParaJugar()) {
            throw new IllegalStateException("No se puede inscribir un equipo en estado " + nuevo.getEstado().getDescripcion());
        }
        if (buscarPorId(nuevo.getId()) != null) {
            throw new IllegalStateException("Ya existe un equipo con el ID: " + nuevo.getId());
        }
        // Unicidad de nombre dentro del mismo juego (permite repetir en otros juegos)
        if (existeEquipoEnJuego(nuevo.getNombreEquipo(), nuevo.getJuego())) {
            throw new IllegalStateException("El equipo '" + nuevo.getNombreEquipo()
                    + "' ya está inscripto en " + nuevo.getJuego() + ".");
        }
        if (contarInscriptosPorJuego(nuevo.getJuego()) >= cupoMaximoPorJuego) {
            throw new IllegalStateException("Cupo máximo (" + cupoMaximoPorJuego + ") alcanzado para " + nuevo.getJuego());
        }
        listaEquipos.add(nuevo);
    }

    public boolean eliminarEquipo(String id) {
        Equipo encontrado = buscarPorId(id);
        if (encontrado != null) {
            return listaEquipos.remove(encontrado);
        }
        return false;
    }

    public void sancionarEquipo(String id) {
        Equipo eq = buscarPorId(id);
        if (eq == null) {
            throw new IllegalArgumentException("Equipo no encontrado.");
        }
        eq.setEstado(EstadoInscripcion.SANCIONADO);
    }

    public void sumarPuntosAEquipo(String id, int puntos) {
        Equipo eq = buscarPorId(id);
        if (eq == null) {
            throw new IllegalArgumentException("Equipo no encontrado.");
        }
        if (!eq.getEstado().isHabilitadoParaJugar()) {
            throw new IllegalStateException("El equipo no está habilitado para sumar puntos (" + eq.getEstado() + ").");
        }
        if (eq instanceof Clasificable) {
            ((Clasificable) eq).sumarPuntosOficiales(puntos);
        } else {
            throw new IllegalStateException("Los equipos de Exhibición no suman puntos oficiales de ranking.");
        }
    }

    /**
     * Simula una fecha competitiva de forma aislada por juego.
     * Requiere al menos 3 equipos Clasificable habilitados dentro del mismo juego.
     * El ganador de cada juego válido recibe +100 puntos oficiales.
     */
    public String simularFechaPorJuego() {
        Random rnd = new Random();
        StringBuilder resumen = new StringBuilder();
        int juegosSimulados = 0;

        for (String juego : JUEGOS_OFICIALES) {
            List<Equipo> todosClasificablesJuego = new ArrayList<>();
            List<Equipo> aptosParaFechaRegular = new ArrayList<>();

            for (Equipo eq : listaEquipos) {
                if (eq.getJuego().equalsIgnoreCase(juego)
                        && eq.getEstado().isHabilitadoParaJugar()
                        && eq instanceof Clasificable) {
                    todosClasificablesJuego.add(eq);

                    // Solo pueden jugar fecha regular los que aún NO llegaron a 500 puntos
                    if (eq.calcularPuntajeRanking() < 500) {
                        aptosParaFechaRegular.add(eq);
                    }
                }
            }

            if (todosClasificablesJuego.size() >= 3) {
                // 1. Disputar fecha regular solo entre quienes tienen menos de 500 pts
                if (!aptosParaFechaRegular.isEmpty()) {
                    int idxGanador = rnd.nextInt(aptosParaFechaRegular.size());
                    Equipo ganadorFecha = aptosParaFechaRegular.get(idxGanador);
                    ((Clasificable) ganadorFecha).sumarPuntosOficiales(100);

                    resumen.append("• ").append(juego).append(": Ganó '")
                           .append(ganadorFecha.getNombreEquipo()).append("' (+100 pts)\n");
                    juegosSimulados++;
                }

                // 2. Revisar cuántos equipos ya alcanzaron los 500 puntos
                List<Equipo> finalistas = new ArrayList<>();
                for (Equipo eq : todosClasificablesJuego) {
                    if (eq.calcularPuntajeRanking() >= 500) {
                        finalistas.add(eq);
                    }
                }

                if (finalistas.size() >= 2) {
                    finalistas.sort((a, b) -> Integer.compare(b.calcularPuntajeRanking(), a.calcularPuntajeRanking()));
                    Equipo fin1 = finalistas.get(0);
                    Equipo fin2 = finalistas.get(1);

                    Equipo campeon = rnd.nextBoolean() ? fin1 : fin2;

                    resumen.append("   [GRAN FINAL - ").append(juego.toUpperCase()).append("] ")
                           .append(fin1.getNombreEquipo()).append(" vs ").append(fin2.getNombreEquipo())
                           .append(" -> CAMPEÓN: ").append(campeon.getNombreEquipo()).append("\n")
                           .append("   -> Nueva temporada en ").append(juego)
                           .append(": equipos clasificables reiniciados a 100 pts y sanciones concluidas.\n");

                    // 3. Resetear todos los equipos clasificables del juego (incluidos sancionados) a 100 pts y CONFIRMADO
                    for (Equipo eq : listaEquipos) {
                        if (eq.getJuego().equalsIgnoreCase(juego)
                                && eq instanceof Clasificable
                                && eq.getEstado() != EstadoInscripcion.ELIMINADO) {
                            eq.setPuntajeBase(100);
                            ((Clasificable) eq).resetearPuntosOficiales();
                            eq.setEstado(EstadoInscripcion.CONFIRMADO);
                        }
                    }
                } else if (finalistas.size() == 1) {
                    resumen.append("   -> '").append(finalistas.get(0).getNombreEquipo())
                           .append("' alcanzó 500 pts y espera rival para la Gran Final.\n");
                }

            } else {
                resumen.append("• ").append(juego).append(": No simulado (mín. 3 clasificables; hay ")
                       .append(todosClasificablesJuego.size()).append(")\n");
            }
        }

        if (juegosSimulados == 0) {
            throw new IllegalStateException(
                "No se puede simular la fecha: ningún juego tiene al menos 3 equipos clasificables habilitados."
            );
        }

        return resumen.toString();
    }
    
    // Devuelve la lista de juegos que cumplen el mínimo de 3 equipos Clasificable habilitados
    public List<String> obtenerJuegosAptosParaTorneo() {
        List<String> aptos = new ArrayList<>();
        for (String juego : JUEGOS_OFICIALES) {
            int count = 0;
            for (Equipo eq : listaEquipos) {
                if (eq.getJuego().equalsIgnoreCase(juego)
                        && eq.getEstado().isHabilitadoParaJugar()
                        && eq instanceof Clasificable) {
                    count++;
                }
            }
            if (count >= 3) {
                aptos.add(juego);
            }
        }
        return aptos;
    }

    /**
     * Simula UNA fecha para un juego específico que está en curso.
     * @return El nombre del equipo CAMPEÓN si en esta fecha se disputó la Gran Final,
     *         o null si el torneo de ese juego aún continúa.
     */
    public String avanzarUnaFechaEnJuego(String juego, StringBuilder logFecha) {
        Random rnd = new Random();
        List<Equipo> todosClasificables = new ArrayList<>();
        List<Equipo> aptosFecha = new ArrayList<>();

        for (Equipo eq : listaEquipos) {
            if (eq.getJuego().equalsIgnoreCase(juego)
                    && eq.getEstado().isHabilitadoParaJugar()
                    && eq instanceof Clasificable) {
                todosClasificables.add(eq);
                if (eq.calcularPuntajeRanking() < 500) {
                    aptosFecha.add(eq);
                }
            }
        }

        if (todosClasificables.size() < 3) {
            return null;
        }

        // 1. Disputar fecha regular entre quienes tienen < 500 pts
        if (!aptosFecha.isEmpty()) {
            Equipo ganadorFecha = aptosFecha.get(rnd.nextInt(aptosFecha.size()));
            ((Clasificable) ganadorFecha).sumarPuntosOficiales(100);
            logFecha.append("[").append(juego).append(": +100 a ")
                    .append(ganadorFecha.getNombreEquipo()).append("]  ");
        }

        // 2. Verificar si 2 equipos llegaron a 500 pts para la Gran Final
        List<Equipo> finalistas = new ArrayList<>();
        for (Equipo eq : todosClasificables) {
            if (eq.calcularPuntajeRanking() >= 500) {
                finalistas.add(eq);
            }
        }

        if (finalistas.size() >= 2) {
            finalistas.sort((a, b) -> Integer.compare(b.calcularPuntajeRanking(), a.calcularPuntajeRanking()));
            Equipo fin1 = finalistas.get(0);
            Equipo fin2 = finalistas.get(1);
            Equipo campeon = rnd.nextBoolean() ? fin1 : fin2;

            // 3. Resetear todos los equipos clasificables del juego a 100 pts y CONFIRMADO
            for (Equipo eq : listaEquipos) {
                if (eq.getJuego().equalsIgnoreCase(juego)
                        && eq instanceof Clasificable
                        && eq.getEstado() != EstadoInscripcion.ELIMINADO) {
                    eq.setPuntajeBase(100);
                    ((Clasificable) eq).resetearPuntosOficiales();
                    eq.setEstado(EstadoInscripcion.CONFIRMADO);
                }
            }
            return campeon.getNombreEquipo() + " (Final vs " + (campeon == fin1 ? fin2.getNombreEquipo() : fin1.getNombreEquipo()) + ")";
        }

        return null; // Aún no hay campeón en este juego
    }
    
    public List<Equipo> obtenerClasificadosPlayoffs() {
        List<Equipo> clasificados = new ArrayList<>();
        for (Equipo eq : listaEquipos) {
            if (eq.getEstado().isHabilitadoParaJugar() && eq instanceof Clasificable) {
                Clasificable clasif = (Clasificable) eq;
                if (clasif.clasificaAPlayoffs(umbralPlayoffs)) {
                    clasificados.add(eq);
                }
            }
        }
        return clasificados;
    }

    public LinkedHashMap<String, Integer> generarReporteInscriptosPorJuego() {
        LinkedHashMap<String, Integer> mapa = new LinkedHashMap<>();
        for (String juego : JUEGOS_OFICIALES) {
            mapa.put(juego, 0);
        }
        for (Equipo eq : listaEquipos) {
            if (eq.getEstado() != EstadoInscripcion.ELIMINADO) {
                mapa.put(eq.getJuego(), mapa.getOrDefault(eq.getJuego(), 0) + 1);
            }
        }
        return mapa;
    }

    public LinkedHashMap<String, Integer> generarReporteRecaudacionPorJuego() {
        LinkedHashMap<String, Integer> mapa = new LinkedHashMap<>();
        for (String juego : JUEGOS_OFICIALES) {
            mapa.put(juego, 0);
        }
        for (Equipo eq : listaEquipos) {
            if (eq.getEstado() != EstadoInscripcion.ELIMINADO) {
                int cuota = (int) Math.round(eq.calcularCuotaInscripcion());
                mapa.put(eq.getJuego(), mapa.getOrDefault(eq.getJuego(), 0) + cuota);
            }
        }
        return mapa;
    }

    public Equipo buscarPorId(String id) {
        for (Equipo eq : listaEquipos) {
            if (eq.getId().equalsIgnoreCase(id)) {
                return eq;
            }
        }
        return null;
    }

    public boolean existeEquipoEnJuego(String nombreEquipo, String juego) {
        for (Equipo eq : listaEquipos) {
            if (eq.getNombreEquipo().equalsIgnoreCase(nombreEquipo.trim())
                    && eq.getJuego().equalsIgnoreCase(juego.trim())) {
                return true;
            }
        }
        return false;
    }

    public int contarInscriptosPorJuego(String juego) {
        int contador = 0;
        for (Equipo eq : listaEquipos) {
            if (eq.getJuego().equalsIgnoreCase(juego) && eq.getEstado() != EstadoInscripcion.ELIMINADO) {
                contador++;
            }
        }
        return contador;
    }

    public void reemplazarLista(List<Equipo> cargados) {
        this.listaEquipos.clear();
        if (cargados != null) {
            this.listaEquipos.addAll(cargados);
        }
    }

    public ArrayList<Equipo> getListaEquipos() {
        return listaEquipos;
    }

    public int getUmbralPlayoffs() {
        return umbralPlayoffs;
    }

    public String getNombreTorneo() {
        return nombreTorneo;
    }
}
