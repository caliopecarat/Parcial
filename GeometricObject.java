import java.util.Date;
import java.util.Scanner;

public class GeometricObject {

    private String color = "white";
    private boolean filled = false;
    private final Date dateCreated;

    public GeometricObject() {
        this.dateCreated = new Date();
    }

    
    public String getColor() {
        return color;
    }

    public boolean isFilled() {
        return filled;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    @Override
    public String toString() {
        return "GeometricObject{color='" + color + "', filled=" + filled + ", dateCreated=" + dateCreated + "}";
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GeometricObject obj = new GeometricObject();

        
        Triangle triangle = obj.new Triangle(3, 4, 5);
        System.out.println(triangle);
        System.out.println("Area: " + triangle.getArea());
        System.out.println("Perimeter: " + triangle.getPerimeter());
        System.out.println("Color: " + triangle.getColor());
        System.out.println("Is filled: " + triangle.isFilled());

        
        System.out.print("\nIngrese el color del triángulo: ");
        String color = scanner.nextLine();

        System.out.print("Ingrese si el triángulo está relleno (true/false): ");
        boolean isFilled = scanner.nextBoolean();

        System.out.println("\nIngrese los lados del triángulo:");
        System.out.print("Lado 1: ");
        double side1 = scanner.nextDouble();
        System.out.print("Lado 2: ");
        double side2 = scanner.nextDouble();
        System.out.print("Lado 3: ");
        double side3 = scanner.nextDouble();

        
        try {
            Triangle triangle2 = obj.new Triangle(side1, side2, side3);
            triangle2.setColor(color);
            triangle2.setFilled(isFilled);

            System.out.println("\n" + triangle2);
            System.out.println("Area: " + triangle2.getArea());
            System.out.println("Perimeter: " + triangle2.getPerimeter());
            System.out.println("Color: " + triangle2.getColor());
            System.out.println("Is filled: " + triangle2.isFilled());
        } catch (IllegalArgumentException e) {
            System.out.println("\nError al crear el triángulo: " + e.getMessage());
        } finally {
           
            scanner.close();
        }
    }

  
    class Circle extends GeometricObject {
        double radius = 1.0;

        public double getArea() {
            return Math.PI * radius * radius;
        }

        public double getPerimeter() {
            return 2 * Math.PI * radius;
        }
    }

    class Rectangle extends GeometricObject {
        double width = 1.0;
        double height = 1.0;

        public double getArea() {
            return width * height;
        }

        public double getPerimeter() {
            return 2 * (width + height);
        }
    }

    public class Triangle extends GeometricObject {
        private final double side1;
        private final double side2;
        private final double side3;

        public Triangle(double side1, double side2, double side3) throws IllegalArgumentException {
            if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
                throw new IllegalArgumentException("Los lados del triángulo deben ser mayores que cero.");
            }
            if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
                throw new IllegalArgumentException("La suma de dos lados debe ser mayor que el tercer lado.");
            }
            this.side1 = side1;
            this.side2 = side2;
            this.side3 = side3;
        }

        public double getArea() {
            double s = (side1 + side2 + side3) / 2.0;
            return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
        }

        public double getPerimeter() {
            return side1 + side2 + side3;
        }

        @Override
        public String toString() {
            return "Triangle{side1=" + side1 + ", side2=" + side2 + ", side3=" + side3 + "}";
        }
    }
}
    

        