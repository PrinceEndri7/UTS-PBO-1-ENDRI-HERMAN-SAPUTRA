public class PegawaiHarian extends Pegawai {
    private double upahPerHari;
    private int jumlahHariKerja;

    public PegawaiHarian(String id, String nama, String posisi, double upahPerHari, int jumlahHariKerja) {
        super(id, nama, posisi);
        setUpahPerHari(upahPerHari);
        setJumlahHariKerja(jumlahHariKerja);
    }

    public double getUpahPerHari() {
        return upahPerHari;
    }

    public void setUpahPerHari(double upahPerHari) {
        if (upahPerHari >= 0) {
            this.upahPerHari = upahPerHari;
        }
    }

    public int getJumlahHariKerja() {
        return jumlahHariKerja;
    }

    public void setJumlahHariKerja(int jumlahHariKerja) {
        if (jumlahHariKerja >= 0) {
            this.jumlahHariKerja = jumlahHariKerja;
        }
    }

    @Override
    public double hitungGaji() {
        return upahPerHari * jumlahHariKerja;
    }
}