/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcial1_ejemplo2;

/**
 *
 * @author ianmo
 */
public class Instrumento {
    private String sonido;
    
    public Instrumento (String sonido){
        this.sonido = sonido;
    }
    
    void sonar(){
        System.out.println(sonido+"-----doing");
    }
    
    void tocarCancion(){
        System.out.println(sonido+"-----Tocando Cancion");
    }
}
