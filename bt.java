package ps;

import java.util.Scanner;

public class bt {

    public static class person {
        String name;
        int age;
        float height;

        public person(String name, int age, float height) {
            this.name = name;
            this.age = age;
            this.height = height;
        }

        public void display() {
            System.out.printf("Tên: %-15s Tuổi: %-10d Chiều Cao: %fm\n", name, age, height);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng người: ");
        int n = sc.nextInt();

        person[] persons = new person[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập tên người: ");
            String name = new Scanner(System.in).nextLine();

            System.out.print("Nhập tuổi: ");
            int age = new Scanner(System.in).nextInt();

            System.out.print("Nhập chiều cao: ");
            float height = new Scanner(System.in).nextFloat();

            persons[i] = new person(name, age, height);
        }

        System.out.println();
        System.out.printf("%-20s %-20s %-20s%n", "Tên", "Tuổi", "Chiều cao");
        System.out.println("-----------------------------------------------------------------------");

        for (person p : persons) {
            p.display();
            System.out.println("-----------------------------------------------------------------------");
        }
    }
}
