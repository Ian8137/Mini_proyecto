/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcial1_ejemplo2;

/**
 *
 * @author ianmo
 */
import java.util.Scanner;
public class Parcial1_ejemplo2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Instrumento i1 = new Instrumento("ding");
        System.out.println(" MENU ");
        System.out.println("1. Piano ");
        System.out.println("2. Guitarra ");
        System.out.println("3. Trompeta");
        System.out.println("4. Triangulo");
        System.out.println("5. Maracas");
        System.out.println("6. Todos juntos");
        System.out.println("Seleccione una opcion (1-6): ");
        String opcion = scan.nextLine();
        
        if (opcion.equals("1")){
            Piano p1 = new Piano("tin");
            p1.sonar();
        }
        if (opcion.equals("2")){
            Guitarra g1 = new Guitarra("tin");
            g1.sonar();
        }
        if (opcion.equals("3")){
            Trompeta t1 = new Trompeta("tin");
            t1.sonar();
        }
        if (opcion.equals("4")){
            Triangulo a1 = new Triangulo();
            a1.sonar();
        }
        if (opcion.equals("5")){
            Maracas m1 = new Maracas();
            m1.sonar();
        }
        if (opcion.equals("6")){
            Instrumento [] i2 = new Instrumento[5];
            i2 [0] = new Piano("pin");
            i2 [1] = new Guitarra("dang");
            i2 [2] = new Trompeta("Boaah");
            i2 [3] = new Triangulo();
            i2 [4] = new Maracas();
            
            for(int i=0;i<=4;i++){
                i2[i].sonar();
            }
        }
    }
    
}
