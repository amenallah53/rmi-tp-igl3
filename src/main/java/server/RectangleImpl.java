package server;

import interfaces.*;
import java.rmi.*;
import java.rmi.server.*;

public class RectangleImpl extends UnicastRemoteObject implements Shape {

    private double w, h;

    public RectangleImpl(double w, double h) throws RemoteException {
        this.w = w;
        this.h = h;
    }

    public double area() {
        return w * h;
    }

    public double perimeter() {
        return 2 * (w + h);
    }

    public String describe() {
        return "Rectangle " + w + "x" + h;
    }
}