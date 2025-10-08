package praktikum2.soal3;

public class Soal3Main {
    public static void main(String[] args) {
        Pegawai p1 = new Pegawai();

        // PENJELASAN: Terjadi 2 kesalahan: typo pada nama objek (pl seharusnya p1) dan tidak ada titik koma (;) di akhir baris.
        // pl.nama = "Roi"
        p1.nama = "Roi";

        // PENJELASAN: Terjadi typo pada nama objek (pl seharusnya p1).
        // pl.asal = "Kingdom of Orvel";
        p1.asal = "Kingdom of Orvel";

        p1.setJabatan("Assasin");

        // PENJELASAN: Variabel 'umur' belum pernah diberi nilai. Untuk mencocokkan output, nilai 17 perlu diinisialisasi terlebih dahulu.
        p1.umur = 17;

        // PENJELASAN: Terjadi typo pada nama objek (pl seharusnya p1) dan teks "Nama Pegawai:" tidak sesuai dengan output yang diminta ("Nama:").
        // System.out.println("Nama Pegawai: " + pl.getNama());
        System.out.println("Nama: " + p1.getNama());

        // PENJELASAN: Terjadi typo pada nama objek (pl seharusnya p1).
        // System.out.println("Asal: " + pl.getAsal());
        System.out.println("Asal: " + p1.getAsal());

        System.out.println("Jabatan: " + p1.jabatan);

        // PENJELASAN: Teks output perlu ditambahkan " tahun" agar sesuai dengan output yang diminta.
        // System.out.println("Umur: " + pl.umur);
        System.out.println("Umur: " + p1.umur + " tahun");
    }
}