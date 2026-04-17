package interfaces;

import java.rmi.*;

public interface ShapeFactory extends Remote {
    Shape createShape(String type, double... params) throws RemoteException;
    String[] availableTypes() throws RemoteException;
}