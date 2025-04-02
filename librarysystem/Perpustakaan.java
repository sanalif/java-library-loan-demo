package librarysystem;

import java.util.ArrayList;

public class Perpustakaan {
    private ArrayList<Buku> koleksiBuku;

    public Perpustakaan() {
        koleksiBuku = new ArrayList<>();
    }
    
    public void tambahBuku(Buku buku) {
        koleksiBuku.add(buku);
    }

    public void tampilkanBuku() {
        System.out.println("----------------------------------------------------------------");
        System.out.println("Judul                    | Penulis           | Tahun | Status");
        System.out.println("----------------------------------------------------------------");
    
        for (Buku buku : koleksiBuku) {
            String judul = buku.getJudul();
            if (judul.length() > 25) judul = judul.substring(0, 22) + "... ";
            while (judul.length() < 25) judul += " ";

            String penulis = buku.getPenulis();
            if (penulis.length() > 18) penulis = penulis.substring(0, 15) + "... ";
            while (penulis.length() < 18) penulis += " ";
    
            String tahun = buku.getTahunTerbit();
            String status = buku.isDipinjam() ? "Dipinjam" : "Tersedia";
    
            System.out.println(judul + "| " + penulis + "| " + tahun + "  | " + status);
        }
    
        System.out.println("----------------------------------------------------------------");
    }
}
