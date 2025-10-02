package org.example;

import java.rmi.Remote;
import java.rmi.RemoteException;

// La interfaz debe extender java.rmi.Remote
public interface Calculator extends Remote {
    // Cada método que será invocado remotamente debe lanzar RemoteException
    int add(int a, int b) throws RemoteException;
    int subtract(int a, int b) throws RemoteException;
}
