package ps;

public class Student extends person {
    private final String studentId;

    public Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    // Triển khai phương thức displayInfo()
    @Override
    public void displayInfo() {
        System.out.println("--------------------------------------------------------");
        System.out.printf("| %-10s | %-31s |\n", "Loại", "Sinh viên");
        System.out.printf("| %-10s | %-31s |\n", "Tên", getName());
        System.out.printf("| %-10s | %-31s |\n", "Tuổi", getAge());
        System.out.printf("| %-10s | %-31s |\n", "ID", studentId);
        System.out.printf("| %-10s | %-31s |\n", "Vai trò", "Học tập");
        System.out.println("--------------------------------------------------------");
    }
}
