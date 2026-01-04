import java.util.Scanner;

public class TryCatch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Digite o primeiro número: ");
            int primeiroNumero = input.nextInt();

            System.out.print("Digite o segundo número: ");
            int segundoNumero = input.nextInt();

            int resultado = primeiroNumero / segundoNumero;
            System.out.println("Resulrado da divisão : " + resultado);

        } catch (ArithmeticException e) {
            System.out.println("Erro: não é possível dividir por zero.");

        } catch (Exception e ) {
            System.out.println("Erro: digite apenas números inteiros.");

        } finally {
            input.close();
            System.out.println("Programa finalizado");
        }
    }
}
