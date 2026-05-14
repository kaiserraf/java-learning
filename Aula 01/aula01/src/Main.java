// import java.util.*; importa tudo dentro de java.util (que não está em outro pacote) --> não recomendado
import java.util.Scanner;


// ==========================================================================
// Fundamentos da linguagem de programação JAVA
// ==========================================================================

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