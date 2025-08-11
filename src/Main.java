import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Quanto você ganha por hora? ");
        double valorHora = en.nextDouble();

        System.out.print("Quantas horas você trabalhou no mês? ");
        double horasTrabalhadas = en.nextDouble();

        double salario = valorHora * horasTrabalhadas;

        System.out.println("O salário total do mês é: R$ " + salario);
    }
}
