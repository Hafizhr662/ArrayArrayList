
package bagian2.arraylist;
import java.util.ArrayList;

public class LathanMandiri2 {
 
    public static void main(String[] args) {
        
        // ====================================================================
        // Soal 1: ArrayList Daftar Belanja
        // ====================================================================
        System.out.println("=== Soal 1: Daftar Belanja ===");
        ArrayList<String> daftarBelanja = new ArrayList<>();
        
        // Menambah 4 item
        daftarBelanja.add("Beras");
        daftarBelanja.add("Minyak Goreng");
        daftarBelanja.add("Gula");
        daftarBelanja.add("Telur");
        
        // Hapus item ke-2 (indeks 1)
        daftarBelanja.remove(1);
        
        // Tampilkan isi list beserta jumlah akhirnya
        System.out.println("Isi daftar belanja: " + daftarBelanja);
        System.out.println("Jumlah akhir item : " + daftarBelanja.size());
        System.out.println();

        
        // ====================================================================
        // Soal 2: Nilai Terbesar di ArrayList Angka
        // ====================================================================
        System.out.println("=== Soal 2: Nilai Terbesar ===");
        ArrayList<Integer> nilai = new ArrayList<>();
        
        // Mengisi 5 angka
        nilai.add(70);
        nilai.add(95);
        nilai.add(69);
        nilai.add(85);
        nilai.add(98);
        
        // Menelusuri seluruh elemen untuk mencari nilai terbesar
      int max = nilai.get(0);
       for (int n : nilai) {
            if (n > max) {
                max = n; 
            }
        }
        System.out.println("Nilai terbesar: " + max);
        System.out.println();

        
        // ====================================================================
        // Soal 3: Nama Berawalan Huruf 'A'
        // ====================================================================
        System.out.println("=== Soal 3: Nama Berawalan Huruf A ===");
        ArrayList<String> nama = new ArrayList<>();
        
        // Memasukkan 6 nama ke dalam ArrayList
        String[] data = {"Aldy", "Reza", "Agus", "Salsabila", "Aditya ", "Doni"};
        for (String d : data) {
            nama.add(d);
        }
        
        // Cetak hanya nama yang diawali huruf A
        System.out.println("Nama yang diawali huruf 'A':");
        for (String n : nama) {
            if (n.startsWith("A")) {
                System.out.println("- " + n);
            }
        }
    }
} 

