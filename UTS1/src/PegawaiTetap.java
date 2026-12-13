public class PegawaiTetap extends Pegawai {
    private double gajiPokok;
    private double tunjangan;

    public PegawaiTetap(String id, String nama, String posisi, double gajiPokok, double tunjangan) {
        super(id, nama, posisi);
        setGajiPokok(gajiPokok);
        setTunjangan(tunjangan);
    }

    public double getGajiPokok() {
        return gajiPokok;
    }

    public void setGajiPokok(double gajiPokok) {
        if (gajiPokok >= 0) {
            this.gajiPokok = gajiPokok;
        }
    }

    public double getTunjangan() {
        return tunjangan;
    }

    public void setTunjangan(double tunjangan) {
        if (tunjangan >= 0) {
            this.tunjangan = tunjangan;
        }
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + tunjangan;
    }
}