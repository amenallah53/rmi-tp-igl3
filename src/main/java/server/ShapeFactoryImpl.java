package server;

import interfaces.*;
import java.rmi.*;
import java.rmi.server.*;

public class ShapeFactoryImpl extends UnicastRemoteObject implements ShapeFactory {

    public ShapeFactoryImpl() throws RemoteException {}

    public Shape createShape(String type, double... params) throws RemoteException {

        switch(type.toLowerCase()) {
            case "circle":
                return new CircleImpl(params[0]);
            case "rectangle":
                return new RectangleImpl(params[0], params[1]);
            case "triangle":
                return new TriangleImpl(params[0], params[1], params[2]);
            default:
                throw new RemoteException("Type inconnu");
        }
    }

    public String[] availableTypes() {
        return new String[]{"circle", "rectangle", "triangle"};
    }
}