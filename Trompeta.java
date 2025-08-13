/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcial1_ejemplo2;

/**
 *
 * @author ianmo
 */
import java.io.File;
import javax.sound.sampled.*;
public class Trompeta extends Instrumento{
    
    public String nombre;
    
    public Trompeta(String sonido) {
        super(sonido);
    }
    
    @Override
    void sonar() {
        try {
            File archivo = new File("C:\\Users\\ianmo\\OneDrive\\Desktop\\Clases Ingenieria en sistemas\\2025 Clases\\4to Semestre\\Programacion II\\Trompeta.wav");

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(archivo);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            System.out.println("Reproduciendo sonido de la Trompeta...");

            Thread.sleep(clip.getMicrosecondLength() / 1000);

        } catch (Exception e) {
            System.out.println("Error al reproducir sonido de guitarra: " + e.getMessage());
        }
    }
}
