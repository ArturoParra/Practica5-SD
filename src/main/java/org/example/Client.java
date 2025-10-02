package org.example;

import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            // "Buscar" el objeto remoto en el registro RMI usando la misma URL
            // Naming.lookup() devuelve un objeto stub (proxy)
            Calculator calculator = (Calculator) Naming.lookup("//localhost/CalculatorService");

            // Invocar los métodos remotos como si fueran locales
            int sumResult = calculator.add(5, 3);
            int subResult = calculator.subtract(10, 4);

            System.out.println("Cliente: Resultado de la suma: " + sumResult);
            System.out.println("Cliente: Resultado de la resta: " + subResult);

        } catch (Exception e) {
            System.err.println("Excepción en el cliente: " + e.toString());
            e.printStackTrace();
        }
    }
}
