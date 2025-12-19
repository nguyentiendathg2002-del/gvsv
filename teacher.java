package ps;

public class teacher extends person {
    private String subject;

    public teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    // Triển khai phương thức displayInfo()
    @Override
    public void displayInfo() {
        System.out.println("--------------------------------------------------------");
        System.out.printf("| %-10s | %-31s |\n", "Loại", "Giáo viên");
        System.out.printf("| %-10s | %-31s |\n", "Tên", getName());
        System.out.printf("| %-10s | %-31s |\n", "Tuổi", getAge());
        System.out.printf("| %-10s | %-31s |\n", "Môn dạy", subject);
        System.out.printf("| %-10s | %-31s |\n", "Vai trò", "Giảng dạy");
        System.out.println("--------------------------------------------------------");
    }
}
