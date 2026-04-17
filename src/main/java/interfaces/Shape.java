package interfaces;

import java.rmi.*;

public interface Shape extends Remote {
    double area() throws RemoteException;
    double perimeter() throws RemoteException;
    String describe() throws RemoteException;
}