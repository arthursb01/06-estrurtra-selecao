import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1, n2;
        double media;
        System.out.println("Primeira nota - > ");
        n1 = sc.nextDouble();
        System.out.println("Segunda nota - > ");
        n2 = sc.nextDouble();

        media = (n1 + n2) / 2;
        System.out.println("media - > " + media);
        if (media >= 6) {
            System.out.println("APROVADO");
        } else {
            System.out.println("REPROVADO");


        }
    }
}










