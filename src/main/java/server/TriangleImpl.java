package server;

import interfaces.*;
import java.rmi.*;
import java.rmi.server.*;

public class TriangleImpl extends UnicastRemoteObject implements Shape {

    private double a, b, c;

    public TriangleImpl(double a, double b, double c) throws RemoteException {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double area() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double perimeter() {
        return a + b + c;
    }

    public String describe() {
        return "Triangle " + a + "," + b + "," + c;
    }
}