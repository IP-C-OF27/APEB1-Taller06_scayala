import java.util.Scanner;
/*
Equipo de fútbol: Generar una solución que permita ingresar jugadores de fútbol;
por cada jugador se debe solicitar:
Nombre el jugador
Posición en el campo de juego
Edad
Estatura
El ciclo de ingreso de información deberá terminar cuando el usuario lo decida. 
Se debe imprimir el siguiente informe (usar una cadena de acumulación) :
Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87
 * @author Sofia
 */
public class Ejercicio05_Equipodefutbol {
    public static void main(String[] args) {
    Scanner tcl = new Scanner(System.in);
    int contador, cant;
    double promEdad, promEst, totalEst = 0, totalEdad = 0;
    double edad, estatura;
    String nombre, posicion;
    System.out.print("Cuantos jugadores va a ingresar: ");
    cant = tcl.nextInt();
    tcl.nextLine();
    for (contador = 1; contador <= cant; contador++) {
         System.out.println("Jugador " + contador);
         System.out.print("Ingrese el nombre del jugador: ");
         nombre = tcl.nextLine();
         System.out.print("Ingrese la posicion del jugador: ");
         posicion = tcl.nextLine();
         System.out.print("Ingrese la edad del jugador: ");
         edad = tcl.nextDouble();
         System.out.print("Ingrese la estatura del jugador: ");
         estatura = tcl.nextDouble();
         tcl.nextLine();

         totalEdad = totalEdad + edad;
         totalEst = totalEst + estatura;

         System.out.println("Nombre: " + nombre);
         System.out.println("Posicion: " + posicion);
         System.out.println("Edad: " + edad);
         System.out.println("Estatura: " + estatura);
   }
promEdad = totalEdad / cant;
promEst = totalEst / cant;

System.out.printf("Promedio de edades: %.1f\n", promEdad);
System.out.printf("Promedio de estaturas: %.2f\n", promEst);
 }
}
/**
 * EVIDENCIA DEL RUN:
 run:
run:
Cuantos jugadores va a ingresar: 5
Jugador 1
Ingrese el nombre del jugador: Alexander Dominguez
Ingrese la posicion del jugador: Arquero
Ingrese la edad del jugador: 32
Ingrese la estatura del jugador: 1,95
Nombre: Alexander Dominguez
Posicion: Arquero
Edad: 32.0
Estatura: 1.95
Jugador 2
Ingrese el nombre del jugador: Xavier Arreaga
Ingrese la posicion del jugador: Defensa
Ingrese la edad del jugador: 24
Ingrese la estatura del jugador: 1,85
Nombre: Xavier Arreaga
Posicion: Defensa
Edad: 24.0
Estatura: 1.85
Jugador 3
Ingrese el nombre del jugador: Moises Caicedo
Ingrese la posicion del jugador: Mediocentro
Ingrese la edad del jugador: 19
Ingrese la estatura del jugador: 1,88
Nombre: Moises Caicedo
Posicion: Mediocentro
Edad: 19.0
Estatura: 1.88
Jugador 4
Ingrese el nombre del jugador: Angel Mena
Ingrese la posicion del jugador: Delantero
Ingrese la edad del jugador: 32
Ingrese la estatura del jugador: 1,75
Nombre: Angel Mena
Posicion: Delantero
Edad: 32.0
Estatura: 1.75
Jugador 5
Ingrese el nombre del jugador: Michael Estrada
Ingrese la posicion del jugador: Delantero
Ingrese la edad del jugador: 27
Ingrese la estatura del jugador: 1,93
Nombre: Michael Estrada
Posicion: Delantero
Edad: 27.0
Estatura: 1.93
Promedio de edades: 26,8
Promedio de estaturas: 1,87
BUILD SUCCESSFUL (total time: 1 minute 51 seconds)
*/