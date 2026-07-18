/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

/**
 *
 * @author bycha
 */
public class Carta {

    private Boolean Cara;
    private String Imagen;
    private Boolean Encontrada;

    public void setCara(Boolean Cara) {
        this.Cara = Cara;
    }

    public void setImagen(String Imagen) {
        this.Imagen = Imagen;
    }

    public void setEncontrada(Boolean Encontrada) {
        this.Encontrada = Encontrada;
    }

    public Carta(Boolean Cara, String Imagen, Boolean Encontrada) {
        this.Cara = Cara;
        this.Imagen = Imagen;
        this.Encontrada = Encontrada;
    }

    
    

    public String convertirEstadoCara(Boolean Cara) {
        return Cara ? "visible" : "Oculta";

    }

    public String convertirEstadoPareja(Boolean Encontrada) {
        return Encontrada ? "Definida" : "Perdida";

    }

}
        
        
    
    

    

