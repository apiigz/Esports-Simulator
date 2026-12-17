/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo;

/**
 *
 * @author pazga
 */

public interface Clasificable {
    void sumarPuntosOficiales(int puntos);
    void resetearPuntosOficiales();
    int getPuntosOficiales();
    int calcularPuntajeRanking();

    default boolean clasificaAPlayoffs(int puntajeMinimo) {
        return calcularPuntajeRanking() >= puntajeMinimo;
    }
}
