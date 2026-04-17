package server;

import interfaces.*;
import java.rmi.*;
import java.rmi.registry.*;

public class MainServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);

            ShapeFactory factory = new ShapeFactoryImpl();
            Naming.rebind("ShapeFactory", factory);

            System.out.println("Serveur prêt...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}