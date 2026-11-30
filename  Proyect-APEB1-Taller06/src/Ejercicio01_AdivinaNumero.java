import java.util.Scanner;
import java.util.Random;
/**
 * Ejercicio 01: "EAdivina un número: Dada la dinámica de juego computacional, 
 * programar una solución que genere un número entero aleatorio entre 1-N , y
 * solicita al usuario lo adivine; dé pistas si es que el usuario falla, 
 * advirtiendo la cantidad de intentos restantes. Si es que no logra adivinar,
 * muestre el mensaje "GAME OVER" ."
 * @author Sofia
 * @version 1.0
 */
public class Ejercicio01_AdivinaNumero {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in); 
        Random ale = new Random();
        int numAle = ale.nextInt(10);
        int numAdv = 0, intentos;
        System.out.println("¿Cuantos intentos quiere?");
        intentos = tcl.nextInt();
        while(intentos > 0) {
            intentos --;
            System.out.println("Pienso en Num (0-20), adivina:");
            numAdv = tcl.nextInt();
            if ( numAdv == numAle)
            {
                System.out.println("Bien, adivinaste");
                break;
            }
            else
                 if (numAle > numAdv)
                     System.out.println("Mal, Es mayor!!");
                 else
                     System.out.println("Mal, es menor");
            intentos++;
    }
        if ( numAdv != numAle)
            System.out.println("GAME OVER");
   } 
}
           
/***
 * EVIDENCIA DEL RUN:
 run:
Pienso en Num (0-20), adivina:
10
Mal, es menor
Pienso en Num (0-20), adivina:
8
Mal, es menor
Pienso en Num (0-20), adivina:
7
Bien, adivinaste
BUILD SUCCESSFUL (total time: 8 seconds)
 */
