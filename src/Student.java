public class Student {
    String studentId;
    String studentName;
    int age;

    public void displayData() {
        System.out.printf("Mã SV: %s - Tên SV: %s - Tuổi: %d\n", this.studentId, this.studentName, this.age);
    }
}