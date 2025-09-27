import java.util.Scanner;

public class Multometro {
    public static void main(String[] args) {
        System.out.println("*** MULTIMETRO ***");
        Scanner consola = new Scanner(System.in);
        // Creacion de variables para almacenar los datos 
        String[] nombres = new String[5];
        float[] velocidades = new float[5];
        int tamañoArray = nombres.length;
        final float VELOCIDAD_MAXIMA = 60;
        float multa = 0;
        final float PORCENTAJE_MULTA = 2.5f;
        // Ciclo for para pedir los datos
        for (int i = 0; i < tamañoArray; i++) {
            System.out.print("Ingrese el nombre del conductor " + (i + 1) + ": ");
            nombres[i] = consola.nextLine();
            System.out.print("Ingrese la velocidad del conductor " + (i + 1) + ": ");
            velocidades[i] = consola.nextFloat();
            System.out.println();
            consola.nextLine();
        }
        // Ciclo for para generar reporte
        System.out.println("---------------------------------------------------------");
        System.out.println("Reporte del multimetro");
        for (int i = 0; i < tamañoArray; i++) {
            if (velocidades[i] > VELOCIDAD_MAXIMA) {
                multa = (velocidades[i] -VELOCIDAD_MAXIMA) * PORCENTAJE_MULTA;
                System.out.printf("\n El conductor %s acaba de recibir una multa por %.2f ; ya que su velocidad es de %.2f", nombres[i],
                multa, velocidades[i]);
                multa = 0;
            } else {
                System.out.printf("\n Conductor numero %s, felicitaciones por cumplir con las normas de transito", nombres[i]);
            }
            
        }
        
        consola.close();
    }
}
