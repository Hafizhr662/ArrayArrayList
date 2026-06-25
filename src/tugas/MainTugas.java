
package tugas;

// Nama: [Moh Hafiz Anshari]
// NPM : [2410010142]

public class MainTugas {
    public static void main(String[] args) {
        
        String[] mataKuliah = {"Pemrograman Berbasis Objek 1", "Struktur Data", "Basis Data"};
        System.out.println("Daftar Mata Kuliah Tersedia:");
        for (int i = 0; i < mataKuliah.length; i++) {
         System.out.println((i + 1) + ". " + mataKuliah[i]);
        }
        System.out.println();

        
        KelasKuliah kelas = new KelasKuliah();
        kelas.tambahMahasiswa(new Mahasiswa("Andy", "23010061", 85.5));
        kelas.tambahMahasiswa(new Mahasiswa("Budi", "23010022", 58.0));
        kelas.tambahMahasiswa(new Mahasiswa("Alex", "23010013", 90.0));
        kelas.tambahMahasiswa(new Mahasiswa("Dewi", "23010064", 72.5));
        kelas.tambahMahasiswa(new Mahasiswa("Haris", "23010055", 45.0));

        // 4. Menampilkan data awal mahasiswa
        System.out.println("Data Awal Mahasiswa di Kelas:");
        kelas.tampilkanSemua();

        // 5. Menampilkan rata-rata nilai dan jumlah mahasiswa yang lulus
        System.out.printf("Rata-rata Nilai Kelas   : %.2f\n", kelas.hitungRataRata());
        System.out.println("Jumlah Mahasiswa Lulus  : " + kelas.jumlahLulus());
        System.out.println("Total Data Mahasiswa    : " + kelas.getJumlahMahasiswa());
        System.out.println();
        
        System.out.println("--- Menambahkan 1 Mahasiswa Baru ---");
        kelas.tambahMahasiswa(new Mahasiswa("Fajar", "2301006", 65.0));

    
        System.out.println("Data Terbaru Mahasiswa di Kelas:");
        kelas.tampilkanSemua();
        System.out.println("Jumlah Data Terbaru     : " + kelas.getJumlahMahasiswa());
        System.out.printf("Rata-rata Nilai Terbaru : %.2f\n", kelas.hitungRataRata());
        System.out.println("Jumlah Mahasiswa Lulus  : " + kelas.jumlahLulus());
    }
}  

