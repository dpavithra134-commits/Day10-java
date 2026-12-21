import java.util.Scanner;
class Fitness {
    String name;
    int age;
    double fitness, amount;
    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Age: ");
        age = sc.nextInt();
        System.out.print("Enter Fitness: ");
        fitness = sc.nextDouble();
        System.out.print("Enter Amount: ");
        amount = sc.nextDouble();
    }
    void calculate() {
        double discount = 0;
        if (fitness > 60) {
            discount = amount * 10 / 100;
            System.out.println("Fitness Level: HIGH");
        }
        else {
            System.out.println("Fitness Level: LOW");
        }
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Fitness: " + fitness);
        System.out.println("Amount: " + amount);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + (amount - discount));
    }
}
public class FitnessMembership {
    public static void main(String[] args) {
        Fitness f = new Fitness();
        f.input();
        f.calculate();
    }
}