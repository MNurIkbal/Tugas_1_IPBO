// ==========================
// ENCAPSULATION (Student)
// ==========================
class Student {
    private int studentId;
    private String name;
    private String email;

    public Student(int studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
    }

    // Getter
    public String getName() {
        return this.name;
    }

    // Setter dengan validasi
    public void setEmail(String newEmail) {
        if (newEmail != null && newEmail.contains("@")) {
            this.email = newEmail;
        } else {
            System.out.println("Invalid email address provided.");
        }
    }

    public String getEmail() {
        return this.email;
    }
}

// ==========================
// ABSTRACTION (Shape & subclasses)
// ==========================
abstract class Shape {
    public String getColor() {
        return "Blue";
    }
    public abstract double calculateArea();
}

class Circle extends Shape {
    private double radius;
    public Circle(double radius) { this.radius = radius; }
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Square extends Shape {
    private double side;
    public Square(double side) { this.side = side; }
    @Override
    public double calculateArea() {
        return side * side;
    }
}

class Triangle extends Shape {
    private double base, height;
    public Triangle(double base, double height) {
        this.base = base; this.height = height;
    }
    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}

// ==========================
// MAIN PROGRAM
// ==========================
public class main {
    public static void main(String[] args) {
        // Encapsulation demo
        Student student1 = new Student(101, "M.Nur Ikbal", "alice@school.com");
        System.out.println("Student 1's Name: " + student1.getName());
        student1.setEmail("ikbalmnur17@gmail.com");
        System.out.println("Updated Email: " + student1.getEmail());

        System.out.println("-------------------------");

        // Abstraction demo
        Shape circle = new Circle(7);
        Shape square = new Square(5);
        Shape triangle = new Triangle(6, 8);

        System.out.printf("Luas Lingkaran: %.2f%n", circle.calculateArea());
        System.out.printf("Luas Persegi: %.2f%n", square.calculateArea());
        System.out.printf("Luas Segitiga: %.2f%n", triangle.calculateArea());
    }
}
