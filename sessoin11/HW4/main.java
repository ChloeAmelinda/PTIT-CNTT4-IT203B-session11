package sessoin11.HW4;

import sessoin11.HW4.dao.PatientDao;

public class main {

    public static void main(String[] args) {

        PatientDao dao = new PatientDao();

        System.out.println("=== TEST SQL INJECTION ===");

        dao.searchPatient("Nguyen Van A");

        dao.searchPatient("' OR '1'='1");
    }
}
// phan 1
//Do nối chuỗi SQL → bị SQL Injection
//' OR '1'='1 làm WHERE luôn TRUE
//→ trả toàn bộ dữ liệu