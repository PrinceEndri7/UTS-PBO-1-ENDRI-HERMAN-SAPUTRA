public abstract class Pegawai {
    protected String id;
    protected String nama;
    protected String posisi;

    public Pegawai(String id, String nama, String posisi) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
    }

    // Getter dan Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id != null && !id.isBlank()) {
            this.id = id;
        }
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.isBlank()) {
            this.nama = nama;
        }
    }

    public String getPosisi() {
        return posisi;
    }

    public void setPosisi(String posisi) {
        if (posisi != null && !posisi.isBlank()) {
            this.posisi = posisi;
        }
    }

    // Method abstract wajib diimplementasikan oleh subclass
    public abstract double hitungGaji();

    // Method bantu untuk menampilkan informasi pegawai secara rapi
    public void tampilkanInfo() {
        System.out.printf("%-8s | %-18s | %-18s | Rp %,12.2f%n",
                id, nama, posisi, hitungGaji());
    }
}