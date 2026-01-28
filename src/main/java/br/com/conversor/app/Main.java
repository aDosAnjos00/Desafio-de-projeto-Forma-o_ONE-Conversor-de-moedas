package br.com.conversor.app;

import br.com.conversor.service.ExchangeRateService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExchangeRateService service = new ExchangeRateService();

        System.out.println("===========MENU CONVERSOR DE MOEDAS===========");

        System.out.println("Moeda de Origem? (Ex: BRL)");
        String from = sc.nextLine().toUpperCase();

        System.out.println("Moeda de destino? (Ex: EUR)");
        String to = sc.nextLine().toUpperCase();

        System.out.println("Valor a converter: ");
        double value = sc.nextDouble();

        try {
            double result = service.convert(value, from, to);
            System.out.printf("Resultado: %.2f %s%n", result, to);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        sc.close();
    }
}