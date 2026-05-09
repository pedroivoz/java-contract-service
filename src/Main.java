import entities.Contrato;
import services.ContratoService;
import services.Paypal;
import services.PagamentoService;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter dfm = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        Integer numeroContrato = null;
        while (numeroContrato == null) {
            try {
                System.out.println("Digite o número do contrato: ");
                numeroContrato = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Número inválido! ");
                sc.nextLine();
            }
        }

        LocalDate dataContrato = null;
        while (dataContrato == null) {
            try {
                System.out.println("Digite o data de contrato do contrato(dd/MM/yyyy): ");
                dataContrato = LocalDate.parse(sc.nextLine(), dfm);
                 }
            catch(DateTimeException e){
            System.out.println("Data inválida !");
            }
        }

        Double valorContrato = null;
        while (valorContrato == null) {
            try {
                System.out.println("Digite o valor do contrato: ");
                System.out.print("R$");
                valorContrato = sc.nextDouble();
                sc.nextLine();
            }
            catch(InputMismatchException e){
                System.out.println("valor inválido !");
                sc.nextLine();
            }
        }

        Integer numeroParcelas = null;
        while (numeroParcelas == null) {
            try {
                System.out.println("Em quantos meses deseja parcelar este contrato? ");
                numeroParcelas = sc.nextInt();
                sc.nextLine();
            }
            catch(InputMismatchException e){
                System.out.println("Quantidades de parcelas inválidas! ");
                sc.nextLine();
            }
        }

        Contrato contrato = new Contrato( numeroContrato, dataContrato, valorContrato );

        ContratoService contratoService = new ContratoService(new Paypal());
        contratoService.parcelar(numeroParcelas, contrato);

        System.out.println(contrato);


        sc.close();

    }
}