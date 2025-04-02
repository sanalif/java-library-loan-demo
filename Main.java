import librarysystem.*;

public class Main {
    public static void main(String[] args) {
        Perpustakaan perpustakaan = new Perpustakaan();
        
        Buku buku1 = new Buku("Pemrograman Java", "John Doe", "2020");
        Buku buku2 = new Buku("Struktur Data", "Jane Smith", "2018");
        
        perpustakaan.tambahBuku(buku1);
        perpustakaan.tambahBuku(buku2);
        
        perpustakaan.tampilkanBuku();
        System.out.println();
        
        User user1 = new User("Ikhsan","U223004");
        
        user1.pinjamBuku(buku1);
        perpustakaan.tampilkanBuku();
        System.out.println();
        
        user1.kembalikanBuku(buku1);
        perpustakaan.tampilkanBuku();
    }
}