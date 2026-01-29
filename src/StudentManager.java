import java.util.Scanner;
import java.util.regex.Pattern;

public class StudentManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] studentList = new String[100];
        int currentSize = 0;
        String regex = "^B\\d{7}$";

        while (true) {
            System.out.println("\nMENU điều khiển");
            System.out.println("1.Hiển thị danh sách MSSV");
            System.out.println("2.Thêm mới MSSV");
            System.out.println("3.Cập nhật MSSV");
            System.out.println("4.Xóa MSSV");
            System.out.println("5.Tìm kiếm MSSV");
            System.out.println("6.Thoát");
            System.out.print("Chọn chức năng: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số từ 1 đến 6!");
                continue;
            }

            switch (choice) {
                case 1:
                    if (currentSize == 0) {
                        System.out.println("Danh sách MSSV đang trống.");
                    } else {
                        System.out.println("--- DANH SÁCH MSSV ---");
                        for (int i = 0; i < currentSize; i++) {
                            System.out.printf("STT: %d | MSSV: %s\n", (i + 1), studentList[i]);
                        }
                    }
                    break;

                case 2:
                        String newId;
                        while (true) {
                            System.out.print("Nhập MSSV mới: ");
                            newId = scanner.nextLine();
                            if (Pattern.matches(regex, newId)) {
                                studentList[currentSize] = newId;
                                currentSize++;
                                System.out.println("Thêm thành công!");
                                break;
                            } else {
                                System.err.println("MSSV phải bắt đầu bằng Bvà có 7 chữ số.");
                            }
                        }

                    break;

                case 3:
                    System.out.print("Nhập vị trícần sửa: ");
                    int editIndex;
                    try {
                        editIndex = Integer.parseInt(scanner.nextLine());
                        if (editIndex < 0 || editIndex >= currentSize) {
                            System.err.println("Vị trí không hợp lệ!");
                        } else {
                            while (true) {
                                System.out.print("Nhập MSSV mới cho vị trí " + editIndex + ": ");
                                String updateId = scanner.nextLine();
                                if (Pattern.matches(regex, updateId)) {
                                    studentList[editIndex] = updateId;
                                    System.out.println("Cập nhật thành công!");
                                    break;
                                } else {
                                    System.err.println(" MSSV phải bắt đầu bằng B và có 7 chữ số.");
                                }
                            }
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Vui lòng nhập số nguyên!");
                    }
                    break;

                case 4:
                    System.out.print("Nhập MSSV cụ thể cần xóa: ");
                    String deleteId = scanner.nextLine();
                    int foundIndex = -1;
                    for (int i = 0; i < currentSize; i++) {
                        if (studentList[i].equals(deleteId)) {
                            foundIndex = i;
                            break;
                        }
                    }

                    if (foundIndex != -1) {
                        for (int i = foundIndex; i < currentSize - 1; i++) {
                            studentList[i] = studentList[i + 1];
                        }
                        studentList[currentSize - 1] = null;
                        currentSize--;
                        System.out.println("Xóa thành công MSSV:");
                    } else {
                        System.err.println("Không tìm thấy MSSV");
                    }
                    break;

                case 5:
                    System.out.print("Nhập chuỗi ký tự tìm kiếm: ");
                    String searchKeyword = scanner.nextLine().toLowerCase();
                    boolean found = false;
                    System.out.println("KẾT QUẢ TÌM KIẾM");
                    for (int i = 0; i < currentSize; i++) {
                        if (studentList[i].toLowerCase().contains(searchKeyword)) {
                            System.out.println(studentList[i]);
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Không tìm thấy kết quả nào.");
                    break;

                case 6:
                    System.out.println("Đang thoát chương trình");
                    System.exit(0);
                    break;

                default:
                    System.err.println("Lựa chọn không hợp lệ");


            }
        }
    }
}