package org.example;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

// La clase implementa la interfaz remota
// Extiende UnicastRemoteObject para ser un objeto remoto "exportable"
public class CalculatorImpl extends UnicastRemoteObject implements Calculator {

    // Es necesario un constructor que lance RemoteException
    protected CalculatorImpl() throws RemoteException {
        super();
    }

    // Implementación de los métodos definidos en la interfaz
    @Override
    public int add(int a, int b) throws RemoteException {
        System.out.println("Servidor: Recibida solicitud de cliente para sumar " + a + " y " + b);
        return a + b;
    }

    @Override
    public int subtract(int a, int b) throws RemoteException {
        System.out.println("Servidor: Recibida solicitud para de cliente restar " + a + " y " + b);
        return a - b;
    }
}
