    abstract class Shape {
        private String name; 
        private static int objectCount = 0; 
        public Shape(String name) {
            this.name = name;
            objectCount++;
        }
    
        public String getName() {
            return name;
        }
    
        public void setName(String name) {
            this.name = name;
        }
    
        public abstract double getVolume();
        public abstract double getSurfaceArea();
    
        public static int getObjectCount() {
            return objectCount;
        }
    
        @Override
        public String toString() {
            return "Фигура: " + name;
        }
    }
    
    
    abstract class SolidFigure extends Shape {
        private String material;
    
        public SolidFigure(String name, String material) {
            super(name);
            this.material = material;
        }
    
        public String getMaterial() {
            return material;
        }
    
        public void setMaterial(String material) {
            this.material = material;
        }
    
        public void printMaterial() {
            System.out.println(getName() + " изготовлен из материала: " + material);
        }
    }
    
    
    class Sphere extends SolidFigure {
        private double radius;
    
        public Sphere(double radius, String material) {
            super("Шар", material);
            this.radius = radius;
        }
    
        public double getRadius() {
            return radius;
        }
    
        public void setRadius(double radius) {
            this.radius = radius;
        }
    
        @Override
        public double getVolume() {
            return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
        }
    
        @Override
        public double getSurfaceArea() {
            return 4 * Math.PI * radius * radius;
        }
    
        public void printInfo() {
            System.out.println(this + "\nРадиус: " + radius +
                    "\nОбъем: " + getVolume() +
                    "\nПлощадь поверхности: " + getSurfaceArea());
        }
    }
    
    class Parallelepiped extends SolidFigure {
        private double a, b, c;
    
        public Parallelepiped(double a, double b, double c, String material) {
            super("Параллелепипед", material);
            this.a = a;
            this.b = b;
            this.c = c;
        }
    
        public double getA() { return a; }
        public double getB() { return b; }
        public double getC() { return c; }
    
        public void setA(double a) { this.a = a; }
        public void setB(double b) { this.b = b; }
        public void setC(double c) { this.c = c; }
    
        @Override
        public double getVolume() {
            return a * b * c;
        }
    
        @Override
        public double getSurfaceArea() {
            return 2 * (a * b + a * c + b * c);
        }
    
        public void printInfo() {
            System.out.println(this + "\nСтороны: " + a + ", " + b + ", " + c +
                    "\nОбъем: " + getVolume() +
                    "\nПлощадь поверхности: " + getSurfaceArea());
        }
    }
    
    
    class Cylinder extends SolidFigure {
        private double radius;
        private double height;
    
        public Cylinder(double radius, double height, String material) {
            super("Цилиндр", material);
            this.radius = radius;
            this.height = height;
        }
    
        public double getRadius() { return radius; }
        public double getHeight() { return height; }
        public void setRadius(double radius) { this.radius = radius; }
        public void setHeight(double height) { this.height = height; }
    
        @Override
        public double getVolume() {
            return Math.PI * radius * radius * height;
        }
    
        @Override
        public double getSurfaceArea() {
            return 2 * Math.PI * radius * (radius + height);
        }
    
        public void printInfo() {
            System.out.println(this + "\nРадиус: " + radius +
                    "\nВысота: " + height +
                    "\nОбъем: " + getVolume() +
                    "\nПлощадь поверхности: " + getSurfaceArea());
        }
    }
    
    
    public class Main {
        public static void main(String[] args) {
            Sphere sphere = new Sphere(5, "Стекло");
            Parallelepiped box = new Parallelepiped(2, 3, 4, "Металл");
            Cylinder cylinder = new Cylinder(3, 10, "Пластик");
    
            sphere.printInfo();
            box.printInfo();
            cylinder.printInfo();
    
            Shape s = new Sphere(2, "Бетон");
            System.out.println("\nПолиморфизм: объем фигуры s = " + s.getVolume());
    
            System.out.println("\nВсего создано фигур: " + Shape.getObjectCount());
        }
    }
