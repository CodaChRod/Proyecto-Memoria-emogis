/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

/**
 *
 * @author bycha
 */
public class Jugador {
    private int Puntaje;
    private int Intento;
    private int Acierto;
    private int Fallo;
    private int ParejasEncontradas;

    public void setPuntaje(int Puntaje) {
        this.Puntaje = Puntaje;
    }

    public void setIntento(int Intento) {
        this.Intento = Intento;
    }

    public void setAcierto(int Acierto) {
        this.Acierto = Acierto;
    }

    public void setFallo(int Fallo) {
        this.Fallo = Fallo;
    }

    public void setParejasEncontradas(int ParejasEncontradas) {
        this.ParejasEncontradas = ParejasEncontradas;
    }

    public Jugador(int Puntaje, int Intento, int Acierto, int Fallo, int ParejasEncontradas) {
        this.Puntaje = Puntaje;
        this.Intento = Intento;
        this.Acierto = Acierto;
        this.Fallo = Fallo;
        this.ParejasEncontradas = ParejasEncontradas;
    }
    
    
    

    public static int ContadorIntentos() {

        return 0;

    }

    public int LimitePuntaje() {
        Puntaje = 0;

        return Puntaje; 

    }
}
