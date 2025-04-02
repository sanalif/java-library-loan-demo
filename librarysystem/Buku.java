package librarysystem;

public class Buku {
    private String judul;
    private String penulis;
    private String tahunTerbit;
    private boolean statusDipinjam;
    private static int jumlahBukuTersedia = 0;

    public Buku(String judul, String penulis, String tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
        this.statusDipinjam = false;
        jumlahBukuTersedia++;
    }

    public String getJudul() { 
        return judul; 
    }
    public void setJudul(String judul) {
        this.judul = judul;
    }
    public String getPenulis() { 
        return penulis; 
    }
    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    public String getTahunTerbit() { 
        return tahunTerbit; 
    }
    public void setTahunTerbit(String tahunTerbit) {
        this.tahunTerbit = tahunTerbit;
    }
    public boolean isDipinjam() { 
        return statusDipinjam; 
    }
    public void setStatusDipinjam(boolean statusDipinjam) {
        this.statusDipinjam = statusDipinjam;
    }
    public static void setJumlahBuku(int jumlahBuku) {
        Buku.jumlahBukuTersedia = jumlahBuku;
    }
    public static int getJumlahBuku() {
        return jumlahBukuTersedia;
    }

    public void pinjamBuku() {
        if (!statusDipinjam){
            statusDipinjam = true;
            System.out.println("Buku " + judul + " telah dipinjam");
        }
        else {
            System.out.println("Buku sedang dipinjam");
        }
    }

    public void kembalikanBuku() {
        if (statusDipinjam){
            statusDipinjam = false;
            System.out.println("Buku " + judul + " telah dikembalikan");
        }
    }  
}
