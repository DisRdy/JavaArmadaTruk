public class ArmadaTrukMenu {
    private TrukMenu[] daftarTruk;
    private int jumlahTruk;

    public ArmadaTrukMenu() {
        this(4);
    }

    public ArmadaTrukMenu(int kapasitasAwal) {
        if (kapasitasAwal < 1) {
            kapasitasAwal = 1;
        }

        daftarTruk = new TrukMenu[kapasitasAwal];
        jumlahTruk = 0;
    }

    public boolean tambahTruk(TrukMenu truk) {
        if (truk == null) {
            return false;
        }

        if (jumlahTruk == daftarTruk.length) {
            perbesarKapasitas();
        }

        daftarTruk[jumlahTruk] = truk;
        jumlahTruk++;
        return true;
    }

    public boolean hapusTruk(int indeks) {
        if (indeks < 0 || indeks >= jumlahTruk) {
            return false;
        }

        for (int i = indeks; i < jumlahTruk - 1; i++) {
            daftarTruk[i] = daftarTruk[i + 1];
        }

        daftarTruk[jumlahTruk - 1] = null;
        jumlahTruk--;
        return true;
    }

    public int getJumlahTruk() {
        return jumlahTruk;
    }

    public boolean isKosong() {
        return jumlahTruk == 0;
    }

    public double getTotalMuatan() {
        double totalMuatan = 0.0;

        for (int i = 0; i < jumlahTruk; i++) {
            totalMuatan += daftarTruk[i].getMuatan();
        }

        return totalMuatan;
    }

    public TrukMenu getTruk(int indeks) {
        if (indeks < 0 || indeks >= jumlahTruk) {
            return null;
        }

        return daftarTruk[indeks];
    }

    private void perbesarKapasitas() {
        TrukMenu[] daftarBaru = new TrukMenu[daftarTruk.length * 2];

        for (int i = 0; i < daftarTruk.length; i++) {
            daftarBaru[i] = daftarTruk[i];
        }

        daftarTruk = daftarBaru;
    }
}
