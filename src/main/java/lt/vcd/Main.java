package lt.vcd;
public class Main {

    public static int calculateArea(int a, int b) {
        return a * b;
    }

    public static double calculateArea(double a, double b) {
        return a * b;
    }

    public static void main(String[] args) {
        System.out.println("Area (int): " + calculateArea(5, 4));
        System.out.println("Area (double): " + calculateArea(5.5, 4.2));
    }
}
