import java.sql.SQLOutput;
import java.util.Calendar;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner stringScan = new Scanner(System.in);
        Scanner intScan = new Scanner(System.in);

        // 01) escreva um código que receba o nome e ano de nascimento de alguem e imprima na tela
        // a seguinte mensagem: "olá [nome], voce tem [idade] anos"
        System.out.println("PRIMEIRO ESTÁGIO:");

        Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);

        System.out.println("Digite seu nome:");
        String name = stringScan.next();

        System.out.println("Digite seu ano de nascimento:");
        int birthYear = intScan.nextInt();
        intScan.nextLine();

        int age = year - birthYear;

        System.out.printf("Olá %s, você tem %s anos \n", name, age);

        // 02) escreva o código que receba o tamanho de um quadrado, calcule sua area e exiba na
        // tela o resultado
        System.out.println("SEGUNDO ESTÁGIO:");

        System.out.println("Digite o tamanho do quadrado em cm:");
        int size = intScan.nextInt();
        intScan.nextLine();

        double area = Math.pow(size,2);

        System.out.printf("Área do quadrado: %s cm² \n", area);

        // 03) escreva o código que receba a base e altura de um retangulo, calcule sua area e
        // exiba na tela o resultado
        System.out.println("TERCEIRO ESTÁGIO:");

        System.out.println("Digite a altura do retangulo em cm:");
        int height = intScan.nextInt();
        intScan.nextLine();

        System.out.println("Digite a base do retangulo em cm:");
        int base = intScan.nextInt();
        intScan.nextLine();

        int areaRectangle = height * base;

        System.out.printf("Área do retangulo: %s cm² \n", areaRectangle);

        // 04) escreva o código que receba nome e idade de duas pessoas e imprima a diferença entre
        // a idade delas
        System.out.println("QUARTO ESTÁGIO:");

        System.out.println("Digite o nome da primeira pessoa:");
        String nameFirst = stringScan.next();
        System.out.println("Digite a idade da primeira pessoa:");
        int ageFirst = intScan.nextInt();
        intScan.nextLine();

        System.out.println("Digite o nome da segunda pessoa:");
        String nameSecond = stringScan.next();
        System.out.println("Digite a idade da segunda pessoa:");
        int ageSecond = intScan.nextInt();
        intScan.nextLine();

        int old, young = 0;

        if(ageFirst > ageSecond){
            old = ageFirst;
            young = ageSecond;
        }else{
            old = ageSecond;
            young = ageFirst;
        }

        int ageDiference = old - young;

        System.out.printf("A diferença de idade é: %s", ageDiference);
    }
}