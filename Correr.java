
// Importando ferramentas prontas do Java para ler o que é digitado e configurar o formato dos números
import java.util.Scanner;
import java.util.Locale;

public class Correr {

    // O "main" é o ponto de partida. Tudo que o Java executa começa aqui dentro
    public static void main(String[] args) {

        // Criar o 'teclado' para ler o console.
        // O .useLocale(Locale.US) faz o Java aceitar PONTO (10.5) em vez de vírgula
        // (10,5)
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        // Exibe a mensagem na tela para o usuário
        System.out.println("Qual sua meta anual, brother?");

        // teclado.nextDouble() lê o número decimal digitado e guarda na variável 'ano'
        double ano = teclado.nextDouble();

        // Faz o cálculo matemático e guarda o resultado na variável 'metaMensal'
        double metaMensal = ano / 12.0;

        // printf = "print formatted" (imprimir formatado)
        // %.2f diz ao Java: "mostre apenas 2 casas decimais para esse número real"
        // %n é um comando para pular uma linha no final
        System.out.printf("Sua meta mensal é: %.2f%n", metaMensal);

        // Fecha o scanner para liberar a memória do computador (boa prática de dev!)
        teclado.close();

    }
}

/*
 * double: É o tipo de gaveta (variável) que guarda números com vírgula (números
 * reais).
 * System.out: É a saída do sistema (sua tela).
 * System.in: É a entrada do sistema (seu teclado).
 * Scanner: É como se fosse um "tradutor" que pega o que você digita e
 * transforma em dados que o Java entende.
 */