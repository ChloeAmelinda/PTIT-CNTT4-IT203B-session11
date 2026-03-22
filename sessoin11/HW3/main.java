package sessoin11.HW3;

import sessoin11.HW3.dao.BedDao;

public class main {
    public static void main(String[] args) {

        BedDao dao = new BedDao();

        System.out.println("=== TEST UPDATE BED ===");

        // Test
        dao.updateBedStatus("Bed_001", "Đang sử dụng"); // tồn tại
        dao.updateBedStatus("Bed_999", "Đang sử dụng"); // không tồn tại
    }
}
//phan 1
//executeUpdate() trả về số dòng bị ảnh hưởng
//= 0 → không tồn tại
//
//0 → cập nhật thành công