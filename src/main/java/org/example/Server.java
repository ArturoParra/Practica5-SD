package org.example;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            // Crear una instancia del objeto de implementación
            CalculatorImpl calculator = new CalculatorImpl();

            // Iniciar el Registro RMI en un puerto (por defecto 1099)
            // Esto es como decirle al "mesero" que empiece a trabajar
            LocateRegistry.createRegistry(1099);

            //  "Vincular" (registrar) el objeto con un nombre único en el registro
            // La URL es rmi://host:puerto/nombreDelServicio
            Naming.rebind("//localhost/CalculatorService", calculator);

            System.out.println("Servidor de Calculadora listo.");

        } catch (Exception e) {
            System.err.println("Excepción en el servidor: " + e.toString());
            e.printStackTrace();
        }
    }
}
