
package bagian1.array;
public class LatihanMandiri1 {
    public static void main(String[] args) {
        
        // --- SOAL 1: Suhu Harian ---
        System.out.println("=== Soal 1 ===");
        double[] suhu = {30.5, 28.0, 33.2, 27.8, 31.1, 29.4}; // [cite: 640]
        double max = suhu[0], min = suhu[0]; // [cite: 641]
        for (double s : suhu) { // [cite: 641]
            if (s > max) max = s; // [cite: 641]
            if (s < min) min = s; // [cite: 642]
        }
        System.out.println("Tertinggi: " + max); // [cite: 642]
        System.out.println("Terendah : " + min); // [cite: 642]
        System.out.println();

        // --- SOAL 2: Nama Hari > 5 Huruf ---
        System.out.println("=== Soal 2 ===");
        String[] hari = {"Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        for (String h : hari) {
            // .length() digunakan untuk menghitung jumlah karakter pada String [cite: 432]
            if (h.length() > 5) { 
                System.out.println("Hari > 5 huruf: " + h);
            }
        }
        System.out.println();

        // --- SOAL 3: Hitung Bilangan Genap ---
        System.out.println("=== Soal 3 ===");
        int[] angka = {4, 8, 15, 16, 23, 42}; // [cite: 433]
        int genap = 0; // [cite: 644]
        for (int a : angka) { // [cite: 644]
            if (a % 2 == 0) genap++; // [cite: 644]
        }
        System.out.println("Jumlah genap: " + genap); // [cite: 645]
    }
    
}
