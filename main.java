package ps;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số lượng sinh viên : ");
        int sv = sc.nextInt();

        System.out.print("Nhập số lượng giảng viên : ");
        int gv = sc.nextInt();

        person[] sinhviens = ThemStudent(sv);
        person[] giangviens = ThemTeacher(gv);

        System.out.println("\n===== DANH SÁCH PERSON =====");

        System.out.println("\n--- DANH SÁCH SINH VIÊN ---");
        for (person p : sinhviens) {
            p.displayInfo();
        }

        System.out.println("\n--- DANH SÁCH GIẢNG VIÊN ---");
        for (person p : giangviens) {
            p.displayInfo();
        }
    }


    static person[] ThemStudent(int sv) {
        Scanner sc = new Scanner(System.in);
        person[] sinhviens = new Student[sv];

        for (int i = 0; i < sv; i++) {
            System.out.print("Nhập tên sinh viên : ");
            String name = new Scanner(System.in).nextLine();

            System.out.print("Nhập tuổi sinh viên : ");
            int age = sc.nextInt();

            System.out.print("Nhập mã sinh viên : ");
            String id = new Scanner(System.in).nextLine();

            sinhviens[i] = new Student(name, age, id);
        }

        return sinhviens;
    }


    static person[] ThemTeacher(int gv) {
        Scanner sc = new Scanner(System.in);
        person[] giangviens = new teacher[gv];

        for (int i = 0; i < gv; i++) {
            System.out.print("Nhập tên giảng viên : ");
            String name = new Scanner(System.in).nextLine();

            System.out.print("Nhập tuổi giảng viên : ");
            int age = sc.nextInt();

            System.out.print("Nhập mã giảng viên : ");
            String id = new Scanner(System.in).nextLine();

            giangviens[i] = new teacher(name, age, id);
        }

        return giangviens;
    }
}
