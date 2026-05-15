// import java.util.*; importa tudo dentro de java.util (que não está em outro pacote) --> não recomendado
// Fundamentos da linguagem de programação JAVA
// ==========================================================================

import java.util.Scanner;

public class Main {

    // variavel de escopo global
    private final static String WELCOME_MESSAGE = "Olá, informe seus dados";
    public static void main(String[] args) {

        // tem que criar um scanner para cada tipo
        Scanner stringScan = new Scanner(System.in); // inicializa scanner
        Scanner intScan = new Scanner(System.in);
        System.out.println(WELCOME_MESSAGE);
        System.out.print("Digite seu nome: \n");
        String name = stringScan.next();
        System.out.println("Digite sua idade:");
        int age = intScan.nextInt();
        System.out.printf("Olá %s, sua idade é %s", name, age);

        // TIPOS PRIMITIVOS
        byte byteNum = 1;
        short shortNum = 2;
        long longNum = 3l;
        float floatNum = 1.1f;
        double doubleNum = 1.2;
        char character = 'R';
        boolean boolStatus = true;

        // BITWISE (bit a bit)
        var value1 = 6;
        var binary1 = Integer.toBinaryString(value1);

        var value2 = 7;
        var binary2 = Integer.toBinaryString(value2);

        var result =  value1 & value2;
        var binaryResult = Integer.toBinaryString(result);

        System.out.printf("primeiro numero da operação %s (seu valor binario %s) \n", value1, binary1);
        System.out.printf("segundo numero da operação %s (seu valor binario %s) \n", value2, binary2);

        System.out.printf("%s & %s = %s (valor binario %s) \n", value1, value2, result, binaryResult);

    }
}
/**
 * Padroes de desenvolvimento e Conceitos
 * 
 * classes -> primeira letra sempre maiuscula -- Classe
 * nomes compostos -> camel case -- camelCase
 * metodos -> minusculo -- method
 * 
 * print -> não pula linha
 * println -> pula linha
 * printf -> imprime com variaveis (lembrar de C)
 * 
*/