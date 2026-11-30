import java.util.Scanner;
/*
Nómina empresa: Realizar un programa Java que permita pedir por teclado el 
nombre de 5 empleados. Por cada empleado se debe solicitar el nombre, número
de días trabajados y costo del día de trabajo. Calcular el valor a cancelar 
por la empresa para cada empleado. Presentar un informe como el siguiente:
NOMBRE	NUMERO DE DÍAS TRABAJADOS    COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1	10	                  2,5                25 $
Nombre 2	11	                  2 dólares	     22 dólares
Nombre 3	9	                  $3	             27 dólares
Nombre 4	5	                  4 dólares	     20 $
Nombre 5	12	                  2 dólares	     24 dólares
 * @author Usuario
 */
public class Ejercicio04_NominaEmpresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombreEmp, reporte = "";
        int numDiasTra, contCiclo = 1;
        double costDia, total;

        while (contCiclo <= 5) {
            System.out.println("Ingrese el nombre de empleado: ");
            nombreEmp = tcl.nextLine();

            System.out.println("Ingrese el numero de dias trabajados: ");
            numDiasTra = tcl.nextInt();

            System.out.println("Ingrese el costo de cada dia trabajado: ");
            costDia = tcl.nextDouble();
            tcl.nextLine();

            total = costDia * numDiasTra;
            reporte = reporte + nombreEmp + "\t\t" + numDiasTra
                    + "\t\t$" + costDia + "\t\t$" + total + "\n";

            contCiclo++;
        }

        System.out.println("NOMBRE\t\tDIAS\t\tCOSTO DIA\tTOTAL");
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Ingrese el nombre de empleado: 
Sofia
Ingrese el numero de dias trabajados: 
10
Ingrese el costo de cada dia trabajado: 
2,5
Ingrese el nombre de empleado: 
Maria
Ingrese el numero de dias trabajados: 
11
Ingrese el costo de cada dia trabajado: 
2
Ingrese el nombre de empleado: 
Marta
Ingrese el numero de dias trabajados: 
9
Ingrese el costo de cada dia trabajado: 
3
Ingrese el nombre de empleado: 
Dayana
Ingrese el numero de dias trabajados: 
5
Ingrese el costo de cada dia trabajado: 
4
Ingrese el nombre de empleado: 
Ale
Ingrese el numero de dias trabajados: 
12
Ingrese el costo de cada dia trabajado: 
2
NOMBRE		DIAS		COSTO DIA	TOTAL
Sofia		10		$2.5		$25.0
Maria		11		$2.0		$22.0
Marta		9		$3.0		$27.0
Dayana		5		$4.0		$20.0
Ale		12		$2.0		$24.0

BUILD SUCCESSFUL (total time: 58 seconds)
*/
