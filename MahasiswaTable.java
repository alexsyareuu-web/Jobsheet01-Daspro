public class MahasiswaTable {
    public static void main(String[] args) {
        String[][] mahasiswa = {
            {"254107020193", "Firman", "Teknik Informatika"},
            {"254107020175", "Valen", "Teknik Informatika"},
            {"254107020170", "Ghafin", "Teknik Informatika"},
            {"254107020174", "Adit", "Teknik Informatika"},
            {"254107020172", "Bagus", "Teknik Informatika"},
            {"254107020005", "Farhan", "Teknik Informatika"},
            {"254107020069", "Linda", "Teknik Informatika"},
            {"254107020183", "Zaki", "Teknik Informatika"},
            {"254107020002", "Arif", "Teknik Informatika"},
            {"254107020099", "Galang", "Teknik Informatika"}
            
        };

        // Header
        System.out.println ("%-15s %-10s %-25s%n", "NIM", "Nama", "Prodi");

        // Data mahasiswa
        for (int i = 0; i < mahasiswa.length; i++) {
            System.out.printf("%-15s %-10s %-25s%n",
                mahasiswa[i][0], mahasiswa[i][1], mahasiswa[i][2]);
        }
    }
}