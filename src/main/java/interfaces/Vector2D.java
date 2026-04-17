package interfaces;

import java.io.Serializable;

public class Vector2D implements Serializable {
    public double x, y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }
}