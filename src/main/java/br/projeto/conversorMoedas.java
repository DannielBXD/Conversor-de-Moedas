package br.projeto;

import br.projeto.ConvertResponse.ConvertResponse;
import br.projeto.ExchangeService.ExchangeService;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class conversorMoedas {
        private static Scanner scanner = new Scanner(System.in);
        private static ExchangeService service = new ExchangeService();

        public static void main(String[] args) {

            while (true) {
                menu();

                int opcao = lerInt("Escolha uma opção; ");

                switch (opcao) {
                    case 1 -> converter("BRL", "USD");
                    case 2 -> converter("USD", "BRL");
                    case 3 -> converter("EUR", "USD");
                    case 4 -> converter("USD", "EUR");
                    case 5 -> converter("ARS", "USD");
                    case 6 -> converter("USD", "ARS");
                    case 9 -> {
                        System.out.println("Encerrando conversor...");
                        return;
                    }
                    default -> System.out.println("opção inválida. Tente novamente.\n");
                }
            }

    }


    private static void menu() {
        System.out.println("1) BRL -> USD");
        System.out.println("2) USD -> BRL");
        System.out.println("3) EUR -> USD");
        System.out.println("4) USD -> USD");
        System.out.println("5) ARS -> USD");
        System.out.println("6) USD -> ARS");
    }

    private static int lerInt(String msg) {
        while(true) {
            try {
                System.out.println(msg);
                return Integer.parseInt(scanner.nextLine());
            }catch (Exception e) {
                System.out.println("Entrada inválida. Digite um número inteiro");
            }
        }
    }

    private static double lerDouble(String msg) {
            while(true) {
                try {
                    System.out.println(msg);
                    return Double.parseDouble(scanner.nextLine().replace(",", "."));
                } catch (Exception e) {
                    System.out.println("Valor inválido. Use números");
                }
            }
    }

    private static void converter(String origem, String destino) {
        System.out.println("\nConversão " + origem + "->" + destino);

        double valor = lerDouble("Digite o valor: ");

        try {
            ConvertResponse resp = service.pair(origem, destino, valor);

            if(!"success".equals(resp.getResult())) {
                System.out.println("Erro: Api não retornou sucesso");
                return;
            }

            System.out.printf("Taxa: %.4f\n", resp.getConversion_rate());
            System.out.printf("Resultado: %.4f %s\n\n",
                    resp.getConversion_result(), destino);
            
        } catch (Exception e) {
            System.out.println("Erro na conversão" + e.getMessage());
        }
    }
}






