import java.util.Scanner;

public class CalculoPromedio {

    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);

        System.out.println("Escriba la nota 1: ");
        double nota1 = lector.nextDouble();

        System.out.println("Escriba la nota 2: ");
        double nota2 = lector.nextDouble();

        System.out.println("Escriba la nota 3: ");
        double nota3 = lector.nextDouble();

        double resultado = (nota1 + nota2 + nota3) / 3;

        System.out.println("El promedio final es: " + resultado);

    }
}
