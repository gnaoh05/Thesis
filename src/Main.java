public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Võ Viết Hoàng", "23020817", "23020817@vnu.edu.vn");
        Student s2 = new Student("Võ Viết B", "23000000", "23000000@vnu.edu.vn");

        Teacher t1 = new Teacher("Nguyễn Văn A", "S007", "nva@vnu.edu.vn", "Ths.");
        Advisor a1 = new Advisor("Hà Văn B", "hvb@company.vn");

        ListSortable<KLTN<Student, ?>> listKLTN = new ListSortable<>();

        listKLTN.add(new KLTN<>("Ứng dụng AI trong giáo dục", s1, t1));
        listKLTN.add(new KLTN<>("Phân tích dữ liệu du lịch", s2, a1));

        System.out.println("=== Danh sách khóa luận trước khi sắp xếp ===");
        listKLTN.print();

        listKLTN.sort();

        System.out.println("\n=== Danh sách khóa luận sau khi sắp xếp theo chữ cái đầu của đề tài ===");
        listKLTN.print();
    }
}
