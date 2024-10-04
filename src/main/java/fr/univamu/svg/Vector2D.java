package fr.univamu.svg;

public record Vector2D(double x, double y) {

    //Addition
    public Vector2D add(Vector2D v) {
     return new Vector2D(x + v.x, y + v.y);
    }

    //Soustraction
    public Vector2D subtract(Vector2D v) {
        return new Vector2D(x - v.x, y - v.y);
    }

    // Multiplication
    public Vector2D multiply(Vector2D v) {
        return new Vector2D(x * v.x, y * v.y);
    }

    //Opposition
    public Vector2D opp(Vector2D v) {
        return new Vector2D(-v.x , -v.y );
    }

    //Multiplication scalair
    public Vector2D scale(double scale) {
        return new Vector2D(x * scale, y * scale);
    }

    // Rotation
    public Vector2D rotate(double angle, Vector2D v) {
        double radians = Math.toRadians(angle);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        return new Vector2D(cos * v.x, -sin * v.y);
    }

    // Polar
    public static Vector2D polar(double radius, double radian) {
        return new Vector2D(radius*Math.cos(radian), radius*Math.sin(radian));
    }

    //Cartesienne
    public static Vector2D cartesian(double x, double y) {
        return new Vector2D(x, y);
    }
}
