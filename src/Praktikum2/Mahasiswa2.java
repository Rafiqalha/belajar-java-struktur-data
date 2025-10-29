package Praktikum2;

public class Mahasiswa2 {

    private long nim;
    private String nama;
    private String asal;

    public Mahasiswa2(long nim, String nama, String asal) {
        this.nim = nim;
        this.nama = nama;
        this.asal = asal;
    }

    public void displayRow() {

        System.out.printf("| %-15d | %-30s | %-20s |%n", nim, nama, asal);
    }

    public long getNim() {

        return nim;
    }

    public String getNama() {
        return nama;
    }
    public String getAsal() {
        return asal;
    }
}
