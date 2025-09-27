import java.util.Scanner;

public class MuyMal {
    public static void main(String[] args) throws Exception {
        Scanner consola = new Scanner(System.in);

        int indiceInicial = 1;
        int contadorMultiplos3 = 0;
        int contadorMultiplos5 = 0;
        int contadorNoEsMultiplo = 0;

        System.out.println("Ingrese un número límite:");
        int numeroLimite = consola.nextInt();

        while (indiceInicial <= numeroLimite) {
            if (indiceInicial % 3 == 0) {
                contadorMultiplos3 ++;
                System.out.println(indiceInicial + " es múltiplo de 3");
            } else if (indiceInicial % 5 == 0) {
                contadorMultiplos5 ++;
                System.out.println(indiceInicial + " es múltiplo de 5");
            } else if (indiceInicial % 3 != 0 && indiceInicial % 5 != 0) {
                contadorNoEsMultiplo ++;
                System.out.println(indiceInicial + " no es múltiplo de 3 ni 5");
            }
            indiceInicial ++;
        }

        System.out.println("Suma de múltiplos de 3: " + contadorMultiplos3);
        System.out.println("Suma de múltiplos de 5: " + contadorMultiplos5);
        System.out.println("Suma del resto: " + contadorNoEsMultiplo);
        consola.close();
    }
}
