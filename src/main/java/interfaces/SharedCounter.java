package interfaces;

import java.rmi.*;

public interface SharedCounter extends Remote {
    void increment() throws RemoteException;
    int getValue() throws RemoteException;
}