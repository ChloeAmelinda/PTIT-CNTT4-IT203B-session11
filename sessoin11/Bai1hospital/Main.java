package sessoin11.Bai1hospital;

import sessoin11.Bai1hospital.dao.PatientDAO;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== DANH SÁCH BỆNH NHÂN ===");

        PatientDAO dao = new PatientDAO();
        dao.getPatients();
    }
}