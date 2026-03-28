/** Cálculo de salario con horas extra

Una persona trabaja cierta cantidad de horas.
Si trabaja más de 40 horas → gana horas extra
Las horas extra se pagan al doble

 */


import java.util.Scanner;   //importar la clase Scanner,
                            //permite leer datos del teclado y pedir información al usuario
/**
  * @author jenef
 */

public class Salario {


    public static double calcularSalario(double horas, double pagoHora) {
        
        double salario;

        if (horas > 40) {
            System.out.println("\nIncluye horas extra");
            double horasExtra = horas - 40;
            salario = (40 * pagoHora) + (horasExtra * pagoHora * 2);
            
        } 
        else {
            salario = horas * pagoHora;
        }

        return salario;
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);    //crea el lector para capturar lo que se escribe

        System.out.println("Ingrese horas trabajadas: ");  
        double horas = sc.nextDouble();   //Sirve para leer decimal

        System.out.println("Ingrese pago por hora: ");
        double pago = sc.nextDouble();

     
        double resultado = calcularSalario(horas, pago); //llama al método
        System.out.println("El salario total es: $" + resultado);

        sc.close();
    }
}
