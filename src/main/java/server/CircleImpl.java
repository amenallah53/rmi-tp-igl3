package server;

import interfaces.*;
import java.rmi.*;
import java.rmi.server.*;

public class CircleImpl extends UnicastRemoteObject implements Shape {

    private double r;

    public CircleImpl(double r) throws RemoteException {
        this.r = r;
    }

    public double area() {
        return Math.PI * r * r;
    }

    public double perimeter() {
        return 2 * Math.PI * r;
    }

    public String describe() {
        return "Circle radius=" + r;
    }
}