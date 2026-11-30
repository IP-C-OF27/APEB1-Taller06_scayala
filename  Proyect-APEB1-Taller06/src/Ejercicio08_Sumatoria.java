import java.util.Scanner;
/*
 Serie numérica 3: Generar e imprimir la siguiente serie y su sumatoria:
sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
 * @author Sofia
 */
public class Ejercicio08_Sumatoria {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int contador;
        double sumaSerie = 0;
        for (contador = 1; contador <= 10; contador++) {
            if (contador % 2 == 0) {
                System.out.print("+1/" + contador);
                sumaSerie = sumaSerie + (1.0 / contador);
            } else {
                System.out.print("-1/" + contador);
                sumaSerie = sumaSerie - (1.0 / contador);
            }
        }
        System.out.printf("\nSumatoria = %.2f\n", sumaSerie);
    }
 }
/**
 * EVIDENCIA DEL RUN
run:
-1/1+1/2-1/3+1/4-1/5+1/6-1/7+1/8-1/9+1/10
Sumatoria = -0,65
BUILD SUCCESSFUL (total time: 0 seconds)
*/
