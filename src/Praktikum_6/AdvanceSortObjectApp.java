package Praktikum_6;

public class AdvanceSortObjectApp {
    public static void main(String[] args) {

        int maxSize = 100;
        AdvanceSortObject data = new AdvanceSortObject(maxSize);

        data.insert(250605110158L, "DEFIRA NAYLA ALFAYANTI", "JOMBANG");
        data.insert(250605110155L, "NURAHMAN ALFARIZI", "MADURA");
        data.insert(250605110161L, "FHAIRUZ PUTRI CAHYANINGRUM", "LAMPUNG");
        data.insert(250605110177L, "ISMAIL SARJI PANE", "SUMATERA SELATAN");
        data.insert(250605110186L, "AHMAD AMIR MUZAKKI", "ACEH");
        data.insert(250605110293L, "AHDA RAYYAN KHOLISNA", "JAKARTA");
        data.insert(250605110291L, "M FATHIN ALHAKIM", "BANDUNG");
        data.insert(250605110286L, "AHMAD RUSDI ROMADHONI HIDAYAT", "JOGJAKARTA");
        data.insert(250605110288L, "RADJA BAHY HARIYONO", "SURABAYA");
        data.insert(250605110001L, "ADIL FERHAN NUR", "MALANG");
        data.insert(250605110265L, "YANUAR FARISKI", "BALI");
        data.insert(250605110259L, "DWI ELVIN RAHMAWATI", "NUSA TENGGARA BARAT");
        data.insert(250605110234L, "FAHMI SHAN YUNIARI", "NUSA TENGGARA TIMUR");
        data.insert(250605110240L, "KANINA ADEKUTARI", "PAPUA");
        data.insert(250605110192L, "FARAH NISATUSHALIHA", "MALUKU");
        data.insert(250605110201L, "ZAFA MASLIKI MAHARDIANSYAH", "MANADO");
        data.insert(250605110150L, "ALFARIDHO ZANUAR RACHMAN", "KALIMANTAN UTARA");
        data.insert(250605110154L, "MUHAMMAD SULTAN DZAKI FAWWAZ", "MALUKU UTARA");
        data.insert(250605110101L, "MAHYA CAHYA BERLIANA S", "GORONTALO");
        data.insert(250605110084L, "JESSYKA AZZAHRA AMALIA PUTRI", "BATAM");


        System.out.println("\n========================= DATA SEBELUM DIURUTKAN =========================\n");
        data.display();

        System.out.println("\n===================== Nama diurutkan dengan Merge Sort =====================\n");
        data.mergeSortbyName();
        data.display();

        System.out.println("\n===================== NIM diurutkan dengan Shell Sort ======================\n");
        data.ShellSortbyNim();
        data.display();

        System.out.println("\n===================== Nama diurutkan dengan Quick Sort =====================\n");
        data.QuickSortbyName();
        data.display();

        System.out.println("\n===================== Asal diurutkan dengan Shell Sort =====================\n");
        data.ShellSortbyAsal();
        data.display();


    }
}