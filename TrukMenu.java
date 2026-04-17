public class TrukMenu extends Kendaraan {
    private static final double GRAVITASI = 9.8;

    private double muatanDalamNewton;
    private double muatanMaksKg;

    public TrukMenu(double muatanMaksKg) {
        super("Truk");
        muatanDalamNewton = 0.0;
        setMuatanMaks(muatanMaksKg);
    }

    public double getMuatan() {
        return newtsToKilo(muatanDalamNewton);
    }

    public double getMuatanMaks() {
        return muatanMaksKg;
    }

    public double getSisaKapasitas() {
        return muatanMaksKg - getMuatan();
    }

    public boolean setMuatanMaks(double muatanMaksKg) {
        if (muatanMaksKg <= 0 || muatanMaksKg < getMuatan()) {
            return false;
        }

        this.muatanMaksKg = muatanMaksKg;
        return true;
    }

    public boolean tambahMuatan(double beratKg) {
        if (beratKg <= 0) {
            return false;
        }

        double muatanBaru = muatanDalamNewton + kiloToNewts(beratKg);
        double totalDalamKg = newtsToKilo(muatanBaru);

        if (totalDalamKg <= muatanMaksKg) {
            setMuatanDalamNewton(muatanBaru);
            return true;
        }

        return false;
    }

    private void setMuatanDalamNewton(double muatanDalamNewton) {
        if (muatanDalamNewton >= 0) {
            this.muatanDalamNewton = muatanDalamNewton;
        }
    }

    private double newtsToKilo(double beratNewton) {
        return beratNewton / GRAVITASI;
    }

    private double kiloToNewts(double beratKg) {
        return beratKg * GRAVITASI;
    }
}
