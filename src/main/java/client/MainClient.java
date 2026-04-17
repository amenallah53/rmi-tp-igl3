package client;

import interfaces.*;
import java.rmi.*;

public class MainClient {
    public static void main(String[] args) {
        try {

            ShapeFactory factory =
                    (ShapeFactory) Naming.lookup("rmi://localhost/ShapeFactory");

            Shape c = factory.createShape("circle", 5);
            Shape r = factory.createShape("rectangle", 4, 3);
            Shape t = factory.createShape("triangle", 3, 4, 5);

            System.out.println(c.describe() + " area=" + c.area());
            System.out.println(r.describe() + " area=" + r.area());
            System.out.println(t.describe() + " area=" + t.area());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}