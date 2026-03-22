package sessoin11.Bai2;

import sessoin11.Bai2.dao.medicineDao;

public class Main {
    static void main(String[] args) {
        medicineDao dao = new medicineDao();

        dao.printAllMedicine();
    }
}
