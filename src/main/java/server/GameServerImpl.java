package server;

import interfaces.*;
import java.rmi.*;
import java.rmi.server.*;
import java.util.*;

public class GameServerImpl extends UnicastRemoteObject {

    private List<GameCallback> clients = new ArrayList<>();

    public GameServerImpl() throws RemoteException {}

    public void register(GameCallback cb) {
        clients.add(cb);
    }

    public void notifyAllClients(String msg) {
        for (GameCallback c : clients) {
            try {
                c.onNotify(msg);
            } catch (Exception e) {}
        }
    }
}