public class Main {
    public static void main(String[] args) {
        //1. Khai báo và khởi tạo 2 đối tượng sinh viên
        Student student1 = new Student();
        Student student2 = new Student();

        //2. Gán giá trị trực tiếp cho từng đối tượng
        student1.studentId   = "SV001";
        student1.studentName = "Nguyễn Văn A";
        student1.age         = 20;

        student2.studentId   = "SV002";
        student2.studentName = "Trần Thị B";
        student2.age         = 22;

        //3. In thông tin từng sinh viên
        System.out.println("--- DANH SÁCH SINH VIÊN ---");
        student1.displayData();
        student2.displayData();
    }
}