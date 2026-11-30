import java.util.Scanner;
/*
Informe de notas: Generar un programa Java que permita ingresar 4 estudiantes; 
por cada uno de ellos ingresa el nombre del estudiante, el promedio de ciclo. 
Presentar el siguiente informe
NOMBRE DEL ESTUDIANTE	 PROMEDIO	         ESTADO
Estudiante 1	           10	                Aprobado
Estudiante 2	           6.9	                Reprobado
Estudiante 3	           7	                Aprobado
Estudiante 4               5	                Reprobado
Atención : con base al valor del promedio, usted debe asignar en cada registro
el ESTADO de: Aprobado o Reprobado . (Nota: se reprueba cuando la nota es menor
a 7 pts.)
 * @author Sofia
 */
public class Ejercicio06_Informedenotas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String estadoEstudiante;
        int contador;
        for (contador = 1; contador <= 4; contador++) {
            System.out.println("Estudiante " + contador);
            System.out.print("Ingrese el nombre del estudiante: ");
            String nombreEstudiante = tcl.nextLine();
            System.out.print("Ingrese el promedio de ciclo: ");
            double promedio = tcl.nextDouble();
            tcl.nextLine();
            if (promedio >= 7)
                estadoEstudiante = "APROBADO";
            else
                estadoEstudiante = "REPROBADO";
            System.out.println(contador + ". Nombre: " + nombreEstudiante
                    + " Promedio: " + promedio + " Estado: " + estadoEstudiante);
        }
    }
}
/**
 * EVIDENCIA DEL RUN:
run:
Estudiante 1
Ingrese el nombre del estudiante: Sofia
Ingrese el promedio de ciclo: 10
1. Nombre: Sofia Promedio: 10.0 Estado: APROBADO
Estudiante 2
Ingrese el nombre del estudiante: Felipe
Ingrese el promedio de ciclo: 6,9
2. Nombre: Felipe Promedio: 6.9 Estado: REPROBADO
Estudiante 3
Ingrese el nombre del estudiante: Dome
Ingrese el promedio de ciclo: 7
3. Nombre: Dome Promedio: 7.0 Estado: APROBADO
Estudiante 4
Ingrese el nombre del estudiante: Bri
Ingrese el promedio de ciclo: 5
4. Nombre: Bri Promedio: 5.0 Estado: REPROBADO
BUILD SUCCESSFUL (total time: 41 seconds)
*/  
   
         

