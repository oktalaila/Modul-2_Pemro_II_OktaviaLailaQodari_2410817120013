package praktikum2.soal3;

// PENJELASAN: Nama class 'Employee' tidak sesuai dengan nama file 'Pegawai.java'. Di Java, nama class publik harus sama dengan nama filenya.
// public class Employee {
public class Pegawai {
    public String nama;

    // PENJELASAN: Tipe data 'char' hanya dapat menampung satu karakter, sedangkan input "Kingdom of Orvel" adalah sebuah String (kalimat).
    // public char asal;
    public String asal;

    public String jabatan;
    public int umur;

    public String getNama() {
        return nama;
    }

    // PENJELASAN: Tipe data kembalian method (String) tidak cocok dengan tipe data asli variabel 'asal' (char). Setelah tipe 'asal' diperbaiki menjadi String, method ini menjadi valid.
    // public String getAsal() {
    //    return asal;
    // }
    public String getAsal() {
        return asal;
    }

    // PENJELASAN: Method ini tidak memiliki parameter untuk menerima nilai jabatan dari luar, dan mencoba menggunakan variabel 'j' yang tidak dideklarasikan.
    // public void setJabatan() {
    //    this.jabatan = j;
    // }
    public void setJabatan(String j) {
        this.jabatan = j;
    }
}