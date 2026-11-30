import java.util.Scanner;
/*
 Factura de compras: Una empresa de comercialización de computadoras realiza
el proceso de venta haciendo un descuento por tipo de cliente:
Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso de que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar los 
siguientes datos:
Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente informe:
Cliente tipo 1, compra computadora con precio $100
 * @author Sofia
 */
public class Ejercicio07_Facturadecompras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int contador;
        double descuento, precioFinal;
        for (contador = 1; contador <= 7; contador++) {
            System.out.println("Cliente " + contador);
            System.out.print("Nombre del cliente: ");
            String nombreCliente = tcl.nextLine();
            System.out.print("Costo de la computadora: ");
            double costoComputadora = tcl.nextDouble();
            System.out.print("Tipo de cliente: ");
            int tipoCliente = tcl.nextInt();
            tcl.nextLine();
            switch (tipoCliente) {
                case 1:
                    descuento = 0.10;
                    break;
                case 2:
                    descuento = 0.20;
                    break;
                default:
                    descuento = 0;
                    break;
            }
            precioFinal = costoComputadora - (costoComputadora * descuento);
            System.out.println(contador + ". Cliente: " + nombreCliente
                    + " Tipo: " + tipoCliente
                    + " Precio del computador: $" + costoComputadora
                    + " Descuento: " + (descuento * 100) + "%"
                    + " Precio Final: $" + precioFinal);
        }
    }
}
/**
 * EVIDENCIA DEL RUN
run:
Cliente 1
Nombre del cliente: Sofia
Costo de la computadora: 100
Tipo de cliente: 1
1. Cliente: Sofia Tipo: 1 Precio del computador: $100.0 Descuento: 10.0% Precio Final: $90.0
Cliente 2
Nombre del cliente: Dayana
Costo de la computadora: 200
Tipo de cliente: 2
2. Cliente: Dayana Tipo: 2 Precio del computador: $200.0 Descuento: 20.0% Precio Final: $160.0
Cliente 3
Nombre del cliente: Alejandra
Costo de la computadora: 3000
Tipo de cliente: 33
3. Cliente: Alejandra Tipo: 33 Precio del computador: $3000.0 Descuento: 0.0% Precio Final: $3000.0
Cliente 4
Nombre del cliente: Felipe
Costo de la computadora: 300
Tipo de cliente: 3
4. Cliente: Felipe Tipo: 3 Precio del computador: $300.0 Descuento: 0.0% Precio Final: $300.0
Cliente 5
Nombre del cliente: Bri
Costo de la computadora: 400
Tipo de cliente: 4
5. Cliente: Bri Tipo: 4 Precio del computador: $400.0 Descuento: 0.0% Precio Final: $400.0
Cliente 6
Nombre del cliente: Paula
Costo de la computadora: 500
Tipo de cliente: 6
6. Cliente: Paula Tipo: 6 Precio del computador: $500.0 Descuento: 0.0% Precio Final: $500.0
Cliente 7
Nombre del cliente: Andra
Costo de la computadora: 6000
Tipo de cliente: 2
7. Cliente: Andra Tipo: 2 Precio del computador: $6000.0 Descuento: 20.0% Precio Final: $4800.0
BUILD SUCCESSFUL (total time: 2 minutes 22 seconds)
*/