package com.conversor;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConversorMoneda {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ApiClient api = new ApiClient();

        while (true) {
            System.out.println("*******************************************************");
            System.out.println("Sea bienvenido/a al Conversor de Moneda.");
            System.out.println("1) Dólar => Peso argentino (USD -> ARS)");
            System.out.println("2) Peso argentino => Dólar (ARS -> USD)");
            System.out.println("3) Dólar => Real brasileño (USD -> BRL)");
            System.out.println("4) Real brasileño => Dólar (BRL -> USD)");
            System.out.println("5) Dólar => Peso colombiano (USD -> COP)");
            System.out.println("6) Peso colombiano => Dólar (COP -> USD)");
            System.out.println("7) Salir");
            System.out.print("Elija una opción válida: ");
            System.out.println();
            System.out.println("*******************************************************");

            int opcion;
            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida. Intente nuevamente.");
                continue;
            }

            if (opcion == 7) {
                System.out.println("¡Gracias por usar el conversor!");
                break;
            }

            String desde = null, hacia = null;
            switch (opcion) {
                case 1 -> { desde = "USD"; hacia = "ARS"; }
                case 2 -> { desde = "ARS"; hacia = "USD"; }
                case 3 -> { desde = "USD"; hacia = "BRL"; }
                case 4 -> { desde = "BRL"; hacia = "USD"; }
                case 5 -> { desde = "USD"; hacia = "COP"; }
                case 6 -> { desde = "COP"; hacia = "USD"; }
                default -> {
                    System.out.println("Opción inválida. Intente nuevamente.");
                    continue;
                }
            }

            System.out.print("Ingrese el monto en " + desde + ": ");
            double monto;
            try {
                monto = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Monto inválido. Intente nuevamente.");
                continue;
            }

            try {
                double tasa = api.obtenerTasa(desde, hacia);
                double resultado = monto * tasa;
                System.out.printf("%.2f %s = %.2f %s%n", monto, desde, resultado, hacia);
            } catch (Exception e) {
                System.out.println("Error al convertir: " + e.getMessage());
            }
            System.out.println();
        }
    }
}
