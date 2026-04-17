public class Kendaraan {
    private String namaKendaraan;

    public Kendaraan() {
        this("Kendaraan");
    }

    public Kendaraan(String namaKendaraan) {
        setNamaKendaraan(namaKendaraan);
    }

    public String getNamaKendaraan() {
        return namaKendaraan;
    }

    public void setNamaKendaraan(String namaKendaraan) {
        this.namaKendaraan = formatNamaKendaraan(namaKendaraan);
    }

    protected String formatNamaKendaraan(String namaKendaraan) {
        if (namaKendaraan == null) {
            return "Kendaraan";
        }

        String hasil = namaKendaraan.trim();

        if (hasil.isEmpty()) {
            return "Kendaraan";
        }

        return hasil;
    }
}
