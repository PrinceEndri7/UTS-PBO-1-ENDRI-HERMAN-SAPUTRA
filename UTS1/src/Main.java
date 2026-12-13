public class Main {
    public static void main(String[] args) {
        // Referensi bertipe superclass Pegawai (Polymorphism)
        Pegawai[] daftarPegawai = new Pegawai[4];
        daftarPegawai[0] = new PegawaiTetap("PGW01", "BUDIONO SIREGAR", "Software Engineer", 8000000, 1500000);
        daftarPegawai[1] = new PegawaiTetap("PGW02", "KUMORO SADUBUDI", "Project Manager", 10000000, 2500000);
        daftarPegawai[2] = new PegawaiHarian("PGW03", "ROCK POKE", " Teknisi Lapangan", 200000, 22);
        daftarPegawai[3] = new PegawaiHarian("PGW04", "OKTAVIAN SATRIA", "Admin Gudang", 300000, 30);

        System.out.println("==========================================================================");
        System.out.printf("%-8s | %-18s | %-18s | %-15s%n", "ID", "Nama", "Posisi", "Total Gaji");
        System.out.println("==========================================================================");

        for (Pegawai p : daftarPegawai) {
            p.tampilkanInfo(); // Memanggil hitungGaji() sesuai tipe objek aktual saat runtime
        }

        System.out.println("==========================================================================");
    }
}