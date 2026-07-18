/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

/**
 *
 * @author bycha
 */
public class Tablero {
    
    private String Tablero;
    private String Revolver;
    private String Posición;
    private Boolean Comparación;
    private Boolean Completado;
    private String Reinicio;
    
    int[][] CartasBase = new int[8][8];
    
   /* 
int[][] CartasPrincipiante = new int[8][8];
int[][] CartasIntermedio = new int[16][16];
int[][] CartasAvanzado = new int[32][32];
*/

    public void setTablero(String Tablero) {
        this.Tablero = Tablero;
    }

    public void setRevolver(String Revolver) {
        this.Revolver = Revolver;
    }

    public void setPosición(String Posición) {
        this.Posición = Posición;
    }

    public void setComparación(Boolean Comparación) {
        this.Comparación = Comparación;
    }

    public void setCompletado(Boolean Completado) {
        this.Completado = Completado;
    }

    public void setReinicio(String Reinicio) {
        this.Reinicio = Reinicio;
    }

    public void setCartasBase(int[][] CartasBase) {
        this.CartasBase = CartasBase;
    }

    public Tablero(String Tablero, String Revolver, String Posición, Boolean Comparación, Boolean Completado, String Reinicio) {
        this.Tablero = Tablero;
        this.Revolver = Revolver;
        this.Posición = Posición;
        this.Comparación = Comparación;
        this.Completado = Completado;
        this.Reinicio = Reinicio;
    }
    public String convertirEstadoComparación(Boolean Comparación) {
        return Comparación ? "Emparejada" : "Sola";

    }
    public String convertirEstadoCompletado(Boolean Completado) {
        return Completado ? "En curso" : "Terminado";

    }
}
