import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class IdadeEmDias {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("--- Calculadora de Idade em Dias ---");
        System.out.println("Por favor, digite sua data de nascimento.");

        LocalDate dataNascimento = null;
        boolean entradaValida = false;

        while (!entradaValida) {

            String diaStr, mesStr, anoStr;
            int dia = 0, mes = 0, ano = 0;

            try {
                System.out.print("Dia (DD): ");
                diaStr = scanner.nextLine();

                System.out.print("Mês (MM): ");
                mesStr = scanner.nextLine();

                System.out.print("Ano (AAAA): ");
                anoStr = scanner.nextLine();

                dia = Integer.parseInt(diaStr.trim());
                mes = Integer.parseInt(mesStr.trim());
                ano = Integer.parseInt(anoStr.trim());

                dataNascimento = LocalDate.of(ano, mes, dia);

                LocalDate hoje = LocalDate.now();
                if (dataNascimento.isAfter(hoje)) {
               
                    System.out.println("\n Erro: A data de nascimento não pode ser no futuro. Tente de novo!");
                    continue;
                }

                entradaValida = true;

            } catch (NumberFormatException e) {
                System.out.println("\n Permitido apenas números inteiros.");
            } catch (java.time.DateTimeException e) {
                System.out.println("\n Data inválida!!!");
            }
        }

        scanner.close();

        LocalDate hoje = LocalDate.now();

        long idadeEmDias = ChronoUnit.DAYS.between(dataNascimento, hoje);


        System.out.println("Data de Nascimento: " + dataNascimento.format(formatter));
        System.out.println("Data Atual: " + hoje.format(formatter));
        System.out.println("A sua idade total, até hoje, é de:");
        System.out.println(":) " + idadeEmDias + " dias :)");
    }
}