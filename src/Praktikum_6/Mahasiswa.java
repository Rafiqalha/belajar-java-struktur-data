package Praktikum_6;

public class Mahasiswa {
    private long nim;
    private String nama;
    private String asal;

    public Mahasiswa(long nim, String nama, String asal) {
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
