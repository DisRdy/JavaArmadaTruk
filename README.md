# Tugas Kelompok OOP - Program Armada Truk

## Deskripsi Program
Program ini adalah aplikasi Java sederhana untuk mengelola armada truk. Pengguna bisa:

- menambah truk
- menghapus truk
- melihat daftar truk
- menambah muatan ke truk tertentu
- melihat jumlah truk
- melihat total muatan seluruh truk

Program ini juga dibuat untuk menunjukkan penerapan konsep OOP, yaitu:

- `access modifier`
- `getter setter`
- `subclass`
- `encapsulation`

## Struktur File

- `Main.java`
- `MenuArmadaTruk.java`
- `ArmadaTrukMenu.java`
- `Kendaraan.java`
- `TrukMenu.java`

## Konsep OOP yang Dipakai

### 1. Access Modifier
Access modifier adalah penanda hak akses pada atribut dan method.

- `private`
  Digunakan agar data hanya bisa diakses dari dalam class itu sendiri.
- `public`
  Digunakan agar constructor dan method bisa dipanggil dari class lain.
- `protected`
  Digunakan agar method masih bisa dipakai oleh class turunan.

Contoh pada program ini:

- `private String namaKendaraan;` di `Kendaraan`
- `private double muatanDalamNewton;` di `TrukMenu`
- `private void perbesarKapasitas()` di `ArmadaTrukMenu`
- `protected String formatNamaKendaraan(...)` di `Kendaraan`

### 2. Getter dan Setter
Getter digunakan untuk mengambil nilai atribut, sedangkan setter digunakan untuk mengubah nilai atribut.

Contoh:

- `getNamaKendaraan()`
- `setNamaKendaraan(String namaKendaraan)`
- `getMuatan()`
- `getMuatanMaks()`
- `setMuatanMaks(double muatanMaksKg)`

### 3. Subclass
Subclass adalah class turunan dari class lain.

Pada program ini:

- `Kendaraan` adalah superclass
- `TrukMenu` adalah subclass karena menggunakan `extends Kendaraan`

Artinya, `TrukMenu` mewarisi atribut dan method tertentu dari `Kendaraan`.

### 4. Encapsulation
Encapsulation adalah proses menyembunyikan data penting di dalam class agar tidak bisa diubah sembarangan.

Pada program ini:

- atribut dibuat `private`
- perubahan data dilakukan lewat method setter atau method khusus
- validasi dilakukan sebelum data disimpan

Contoh:

- `muatanMaksKg` tidak diubah langsung dari luar class
- perubahan kapasitas dilakukan lewat `setMuatanMaks(...)`
- perubahan muatan internal dilakukan lewat `setMuatanDalamNewton(...)`

## Penjelasan Setiap File

## 1. Main.java
File ini adalah titik awal program.

```java
public class Main {
    public static void main(String[] args) {
        MenuArmadaTruk menu = new MenuArmadaTruk();
        menu.jalankan();
    }
}
```

Penjelasan:

- `public class Main`
  Class utama yang pertama kali dijalankan.
- `public static void main(String[] args)`
  Method utama Java. Program mulai dari sini.
- `MenuArmadaTruk menu = new MenuArmadaTruk();`
  Membuat object menu.
- `menu.jalankan();`
  Menjalankan seluruh alur program.

## 2. Kendaraan.java
Class ini adalah superclass atau class induk.

```java
public class Kendaraan {
    private String namaKendaraan;
```

Penjelasan:

- `private String namaKendaraan;`
  Menyimpan nama kendaraan. Dibuat `private` agar aman dan tidak bisa diakses langsung dari luar class.

### Constructor

```java
public Kendaraan() {
    this("Kendaraan");
}
```

- Constructor default.
- Jika tidak ada nama yang diberikan, maka nama kendaraan otomatis menjadi `"Kendaraan"`.

```java
public Kendaraan(String namaKendaraan) {
    setNamaKendaraan(namaKendaraan);
}
```

- Constructor dengan parameter.
- Saat object dibuat, nama kendaraan langsung diatur lewat setter.

### Getter dan Setter

```java
public String getNamaKendaraan() {
    return namaKendaraan;
}
```

- Getter untuk mengambil nama kendaraan.

```java
public void setNamaKendaraan(String namaKendaraan) {
    this.namaKendaraan = formatNamaKendaraan(namaKendaraan);
}
```

- Setter untuk mengubah nama kendaraan.
- Setter ini tidak langsung menyimpan nilai, tetapi memanggil method validasi terlebih dahulu.

### Method Protected

```java
protected String formatNamaKendaraan(String namaKendaraan)
```

Fungsi method ini:

- mengecek apakah input `null`
- mengecek apakah input kosong
- merapikan input dengan `trim()`
- jika input tidak valid, akan mengembalikan nilai default `"Kendaraan"`

Kenapa `protected`:

- method ini tetap disembunyikan dari luar
- tetapi masih bisa dipakai kalau nanti ada subclass lain dari `Kendaraan`

## 3. TrukMenu.java
Class ini adalah subclass dari `Kendaraan`.

```java
public class TrukMenu extends Kendaraan
```

Artinya:

- `TrukMenu` mewarisi sifat umum dari `Kendaraan`
- ini adalah contoh inheritance atau subclass

### Atribut

```java
private static final double GRAVITASI = 9.8;
private double muatanDalamNewton;
private double muatanMaksKg;
```

Penjelasan:

- `GRAVITASI`
  Konstanta untuk konversi kilogram ke Newton.
- `muatanDalamNewton`
  Menyimpan muatan sebenarnya dalam satuan Newton.
- `muatanMaksKg`
  Menyimpan batas maksimal muatan dalam kilogram.

Semua atribut penting dibuat `private` agar data terlindungi.

### Constructor

```java
public TrukMenu(double muatanMaksKg) {
    super("Truk");
    muatanDalamNewton = 0.0;
    setMuatanMaks(muatanMaksKg);
}
```

Penjelasan:

- `super("Truk")`
  Memanggil constructor milik `Kendaraan`.
- `muatanDalamNewton = 0.0`
  Saat awal dibuat, truk belum membawa muatan.
- `setMuatanMaks(muatanMaksKg)`
  Nilai kapasitas maksimal disimpan melalui setter agar tervalidasi.

### Method Getter

```java
public double getMuatan()
```

- Mengambil muatan saat ini dalam kilogram.
- Nilai aslinya disimpan dalam Newton, lalu dikonversi.

```java
public double getMuatanMaks()
```

- Mengambil kapasitas maksimal truk.

```java
public double getSisaKapasitas()
```

- Menghitung sisa kapasitas truk:
  `muatanMaksKg - getMuatan()`

### Method Setter

```java
public boolean setMuatanMaks(double muatanMaksKg)
```

Fungsi:

- mengecek apakah kapasitas lebih dari 0
- mengecek apakah kapasitas baru tidak lebih kecil dari muatan yang sudah ada
- jika valid, data disimpan
- jika tidak valid, method mengembalikan `false`

Ini menunjukkan encapsulation karena data tidak bisa diubah sembarangan.

### Method Tambah Muatan

```java
public boolean tambahMuatan(double beratKg)
```

Fungsi method ini:

- mengecek apakah input muatan valid
- menghitung muatan baru
- mengonversi kilogram ke Newton
- memastikan muatan tidak melebihi kapasitas maksimal
- jika valid, muatan disimpan

Jika muatan melebihi batas, method akan mengembalikan `false`.

### Method Private

```java
private void setMuatanDalamNewton(double muatanDalamNewton)
```

- Method ini hanya boleh dipakai di dalam class `TrukMenu`.
- Fungsinya menjaga agar nilai muatan internal tidak negatif.

```java
private double newtsToKilo(double beratNewton)
private double kiloToNewts(double beratKg)
```

- Dua method ini dipakai untuk konversi satuan.
- Dibuat `private` karena hanya digunakan di dalam class ini.

## 4. ArmadaTrukMenu.java
Class ini berfungsi untuk mengelola kumpulan object `TrukMenu`.

### Atribut

```java
private TrukMenu[] daftarTruk;
private int jumlahTruk;
```

Penjelasan:

- `daftarTruk`
  Array untuk menyimpan object truk.
- `jumlahTruk`
  Menyimpan jumlah truk yang sedang aktif di dalam array.

### Constructor

```java
public ArmadaTrukMenu() {
    this(4);
}
```

- Constructor default.
- Kapasitas awal array dibuat 4.

```java
public ArmadaTrukMenu(int kapasitasAwal)
```

- Constructor dengan parameter.
- Jika kapasitas awal kurang dari 1, nilainya diperbaiki menjadi 1.

### Method tambahTruk

```java
public boolean tambahTruk(TrukMenu truk)
```

Fungsi:

- mengecek apakah object truk `null`
- jika array penuh, panggil `perbesarKapasitas()`
- simpan truk ke array
- tambahkan jumlah truk

### Method hapusTruk

```java
public boolean hapusTruk(int indeks)
```

Fungsi:

- mengecek apakah indeks valid
- jika valid, data di belakangnya digeser ke kiri
- posisi terakhir dikosongkan
- jumlah truk dikurangi

### Method getJumlahTruk

```java
public int getJumlahTruk()
```

- Mengembalikan jumlah truk yang tersimpan.

### Method isKosong

```java
public boolean isKosong()
```

- Mengecek apakah armada masih kosong.

### Method getTotalMuatan

```java
public double getTotalMuatan()
```

- Menjumlahkan muatan semua truk di dalam array.

### Method getTruk

```java
public TrukMenu getTruk(int indeks)
```

- Mengambil object truk berdasarkan indeks.
- Jika indeks salah, method mengembalikan `null`.

### Method perbesarKapasitas

```java
private void perbesarKapasitas()
```

Fungsi:

- membuat array baru dengan ukuran dua kali lebih besar
- menyalin isi array lama ke array baru
- mengganti array lama dengan array baru

Method ini dibuat `private` karena hanya dipakai di dalam class `ArmadaTrukMenu`.

## 5. MenuArmadaTruk.java
Class ini menangani interaksi user lewat menu.

### Atribut

```java
private final Scanner input;
```

- Digunakan untuk membaca input dari keyboard.
- Dibuat `private` agar hanya dipakai di dalam class ini.

### Constructor

```java
public MenuArmadaTruk() {
    input = new Scanner(System.in);
}
```

- Membuat object `Scanner` saat menu dijalankan.

### Method jalankan

```java
public void jalankan()
```

Method ini adalah pusat alur program.

Fungsinya:

- membuat object `ArmadaTrukMenu`
- menjalankan perulangan menu
- membaca pilihan user
- memanggil method yang sesuai berdasarkan pilihan menu

### Method tampilkanMenu

```java
private void tampilkanMenu()
```

- Menampilkan daftar menu ke layar.

### Method prosesTambahTruk

```java
private void prosesTambahTruk(ArmadaTrukMenu armada)
```

Fungsi:

- meminta input kapasitas maksimal
- membuat object `TrukMenu`
- menambahkan truk ke armada
- menampilkan pesan berhasil atau gagal

### Method prosesHapusTruk

```java
private void prosesHapusTruk(ArmadaTrukMenu armada)
```

Fungsi:

- mengecek apakah armada kosong
- menampilkan daftar truk
- meminta nomor truk
- menghapus truk sesuai pilihan user

### Method tampilkanDaftarTruk

```java
private void tampilkanDaftarTruk(ArmadaTrukMenu armada)
```

Fungsi:

- menampilkan seluruh truk dalam armada
- menampilkan nama kendaraan, muatan saat ini, dan muatan maksimal

### Method prosesTambahMuatan

```java
private void prosesTambahMuatan(ArmadaTrukMenu armada)
```

Fungsi:

- mengecek apakah armada kosong
- menampilkan daftar truk
- meminta nomor truk
- meminta berat muatan
- memanggil `tambahMuatan()` pada object truk yang dipilih

### Method bacaInt

```java
private int bacaInt(String pesan)
```

Fungsi:

- membaca input bilangan bulat
- jika input salah, user diminta mengulang

### Method bacaDouble

```java
private double bacaDouble(String pesan)
```

Fungsi:

- membaca input angka desimal
- mengganti koma menjadi titik
- jika input salah, user diminta mengulang

### Method bacaDoublePositif

```java
private double bacaDoublePositif(String pesan)
```

Fungsi:

- membaca input angka desimal
- memastikan nilainya lebih dari 0

## Alur Kerja Program

1. Program dimulai dari `Main.java`
2. `Main` memanggil `MenuArmadaTruk`
3. User memilih menu
4. Menu akan memanggil method yang sesuai
5. Data truk disimpan di `ArmadaTrukMenu`
6. Setiap truk direpresentasikan oleh object `TrukMenu`
7. `TrukMenu` mewarisi data umum dari `Kendaraan`

## Kesimpulan
Program ini menunjukkan penerapan dasar OOP dalam Java dengan cukup jelas:

- `Kendaraan` sebagai superclass
- `TrukMenu` sebagai subclass
- data penting disimpan dengan `private`
- data diakses lewat getter dan setter
- object truk dikelola dalam class armada
- menu digunakan sebagai penghubung antara user dan object

Program ini sederhana, tetapi sudah cukup untuk menunjukkan konsep dasar OOP dalam tugas presentasi.
