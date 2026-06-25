
package bagian2.arraylist;
import java.util.ArrayList; 
public class Latihan3 {
  public static void main(String[] args) { 
    // Membuat ArrayList kosong yang menampung String 
        ArrayList<String> mahasiswa = new ArrayList<>();
        
    // add() menambah elemen di akhir 
    mahasiswa.add("reza"); 
    mahasiswa.add("aldy"); 
    mahasiswa.add("agus"); 
    
    System.out.println("Isi list : " + mahasiswa); 
    System.out.println("Jumlah   : " + mahasiswa.size()); 
    System.out.println("Index1 :"+mahasiswa.get(1));
  }
}
