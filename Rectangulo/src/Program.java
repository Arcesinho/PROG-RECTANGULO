import java.util.Scanner;
public class Program {

    public static void main(String[] args) {

        System.out.println("Introduce la base: ");
        Scanner sc1 = new Scanner(System.in);
        double base = sc1.nextDouble();

        System.out.println("Introduce la altura: ");
        Scanner sc2 = new Scanner(System.in);
        double height = sc2.nextDouble();

        Rectangulo rectangulo1 = new Rectangulo(base, height);

        System.out.println("La base es " + rectangulo1.getArea(base, height));
        System.out.println("El perímetro es " + rectangulo1.getPerimeter(base, height));


    }
}
