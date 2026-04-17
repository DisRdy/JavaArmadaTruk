import java.util.Scanner;

public class MenuArmadaTruk {
    private final Scanner input;

    public MenuArmadaTruk() {
        input = new Scanner(System.in);
    }

    public void jalankan() {
        ArmadaTrukMenu armada = new ArmadaTrukMenu();
        boolean jalan = true;

        while (jalan) {
            tampilkanMenu();
            int pilihan = bacaInt("Pilih menu: ");
            System.out.println();

            switch (pilihan) {
                case 1:
                    prosesTambahTruk(armada);
                    break;
                case 2:
                    prosesHapusTruk(armada);
                    break;
                case 3:
                    tampilkanDaftarTruk(armada);
                    break;
                case 4:
                    prosesTambahMuatan(armada);
                    break;
                case 5:
                    System.out.println("Jumlah truk saat ini: " + armada.getJumlahTruk());
                    break;
                case 6:
                    System.out.printf("Total muatan seluruh truk: %.2f kg%n", armada.getTotalMuatan());
                    break;
                case 0:
                    jalan = false;
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak tersedia.");
                    break;
            }

            System.out.println();
        }
    }

    private void tampilkanMenu() {
        System.out.println("=== MENU ARMADA TRUK ===");
        System.out.println("1. Tambah truk");
        System.out.println("2. Hapus truk");
        System.out.println("3. Lihat daftar truk");
        System.out.println("4. Tambah muatan ke truk");
        System.out.println("5. Lihat jumlah truk");
        System.out.println("6. Lihat total muatan");
        System.out.println("0. Keluar");
    }

    private void prosesTambahTruk(ArmadaTrukMenu armada) {
        double muatanMaks = bacaDoublePositif("Masukkan muatan maksimal truk (kg): ");
        boolean berhasil = armada.tambahTruk(new TrukMenu(muatanMaks));

        if (berhasil) {
            System.out.println("Truk berhasil ditambahkan.");
        } else {
            System.out.println("Truk gagal ditambahkan.");
        }
    }

    private void prosesHapusTruk(ArmadaTrukMenu armada) {
        if (armada.isKosong()) {
            System.out.println("Belum ada truk yang bisa dihapus.");
            return;
        }

        tampilkanDaftarTruk(armada);
        int nomorTruk = bacaInt("Masukkan nomor truk yang akan dihapus: ");
        boolean berhasil = armada.hapusTruk(nomorTruk - 1);

        if (berhasil) {
            System.out.println("Truk berhasil dihapus.");
        } else {
            System.out.println("Nomor truk tidak valid.");
        }
    }

    private void tampilkanDaftarTruk(ArmadaTrukMenu armada) {
        if (armada.isKosong()) {
            System.out.println("Armada masih kosong.");
            return;
        }

        System.out.println("Daftar truk:");
        for (int i = 0; i < armada.getJumlahTruk(); i++) {
            TrukMenu truk = armada.getTruk(i);
            System.out.printf(
                "%d. %s, muatan saat ini: %.2f kg, muatan maksimal: %.2f kg%n",
                i + 1,
                truk.getNamaKendaraan(),
                truk.getMuatan(),
                truk.getMuatanMaks()
            );
        }
    }

    private void prosesTambahMuatan(ArmadaTrukMenu armada) {
        if (armada.isKosong()) {
            System.out.println("Belum ada truk. Tambahkan truk terlebih dahulu.");
            return;
        }

        tampilkanDaftarTruk(armada);
        int nomorTruk = bacaInt("Masukkan nomor truk yang akan ditambah muatannya: ");
        TrukMenu truk = armada.getTruk(nomorTruk - 1);

        if (truk == null) {
            System.out.println("Nomor truk tidak valid.");
            return;
        }

        double berat = bacaDoublePositif("Masukkan berat muatan yang akan ditambahkan (kg): ");
        boolean berhasil = truk.tambahMuatan(berat);

        if (berhasil) {
            System.out.printf("Muatan berhasil ditambahkan. Muatan sekarang: %.2f kg%n", truk.getMuatan());
        } else {
            System.out.println("Muatan gagal ditambahkan karena melebihi kapasitas.");
        }
    }

    private int bacaInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();

            try {
                return Integer.parseInt(teks);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat.");
            }
        }
    }

    private double bacaDouble(String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim().replace(',', '.');

            try {
                return Double.parseDouble(teks);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    private double bacaDoublePositif(String pesan) {
        while (true) {
            double nilai = bacaDouble(pesan);

            if (nilai > 0) {
                return nilai;
            }

            System.out.println("Nilai harus lebih dari 0.");
        }
    }
}
