package interfaces;

import java.rmi.*;

public interface GameCallback extends Remote {
    void onNotify(String msg) throws RemoteException;
}