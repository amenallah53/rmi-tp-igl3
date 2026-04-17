package client;

import interfaces.*;
import java.rmi.*;
import java.rmi.server.*;

public class GameCallbackImpl extends UnicastRemoteObject implements GameCallback {

    public GameCallbackImpl() throws RemoteException {}

    public void onNotify(String msg) {
        System.out.println("Notification: " + msg);
    }
}