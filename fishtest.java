public class Main {
    public static void main(String[] args) {
        // Soal 6: Inisialisasi 2 ikan baru
        // Catatan: Karena properti nama juga digunakan, kita bisa tambahkan instance variable 'name' 
        // atau sesuaikan dengan struktur constructor. Di sini kita buat constructor yang mengakomodasi nama juga,
        // atau kita set setelah instansiasi. Mari sesuaikan class Fish agar lebih fleksibel.
        
        Fish fish1 = new Fish("Amber", "AngelFish", 5);
        Fish fish2 = new Fish("James", "Guppy", 3);

        // Soal 7 & 9: Menguji method nicestFish dengan dua ikan
        Fish nicestTwo = Fish.nicestFish(fish1, fish2);
        System.out.println("Ikan paling ramah (antara 2 ikan): " + nicestTwo.typeOfFish 
                           + " (Keramahan: " + nicestTwo.getFriendliness() + ")");

        // Soal 8 & 9: Menguji method nicestFish dengan variable argument (bisa lebih dari 2 ikan)
        Fish fish3 = new Fish("Budi", "Betta", 1);
        Fish fish4 = new Fish("Siti", "Goldfish", 4);

        Fish nicestVarargs = Fish.nicestFish(fish1, fish2, fish3, fish4);
        System.out.println("Ikan paling ramah (dari daftar varargs): " + nicestVarargs.typeOfFish 
                           + " (Keramahan: " + nicestVarargs.getFriendliness() + ")");
    }
}

class Fish {
    // Soal 1: Instance variable typeOfFish dan friendliness
    String name; // Tambahan properti nama untuk identifikasi ikan
    String typeOfFish;
    int friendliness;

    // Soal 2: Default constructor (tanpa parameter)
    public Fish() {
        this.name = "Unknown";
        this.typeOfFish = "Unknown";
        this.friendliness = 3;
    }

    // Soal 3: Constructor dengan parameter (Overloading Constructor)
    public Fish(String typeOfFish, int friendliness) {
        this.typeOfFish = typeOfFish;
        this.friendliness = friendliness;
    }

    // Constructor tambahan untuk mendukung Nama, Jenis, dan Keramahan sekaligus (Soal 6)
    public Fish(String name, String typeOfFish, int friendliness) {
        this.name = name;
        this.typeOfFish = typeOfFish;
        this.friendliness = friendliness;
    }

    // Soal 4: Penjelasan Overloading Constructor
    /*
     * Mengapa dimungkinkan memiliki lebih dari satu constructor dengan nama sama?
     * Karena Java membedakan constructor berdasarkan tanda tangan (signature) method-nya, 
     * yaitu jumlah, tipe, dan urutan parameter yang diterima (parameter overloading).
     */

    // Soal 5: Method getFriendliness()
    public int getFriendliness() {
        return this.friendliness;
    }

    // Soal 7: Method nicestFish menerima dua parameter ikan
    public static Fish nicestFish(Fish f1, Fish f2) {
        if (f1.getFriendliness() >= f2.getFriendliness()) {
            return f1;
        } else {
            return f2;
        }
    }

    // Soal 8: Modifikasi nicestFish() menjadi variable argument method (varargs)
    public static Fish nicestFish(Fish... fishes) {
        if (fishes.length == 0) return null;
        
        Fish temp = fishes[0];
        for (int i = 1; i < fishes.length; i++) {
            if (fishes[i].getFriendliness() > temp.getFriendliness()) {
                temp = fishes[i];
            }
        }
        return temp;
    }
}
```[cite: 5, 6]

---

## 3. Analisis Access Modifier (Soal 10)

* **a. Sebuah class Employee mencatat nama, alamat, gaji, dan nomor telepon:**
  * **Access Modifier Terbaik:** `private` (atau *default/protected* untuk variabelnya, dengan akses melalui metode *getter* dan *setter* public). Hal ini menerapkan prinsip *encapsulation* (enkapsulasi) agar data sensitif seperti gaji tidak bisa diubah sembarangan dari luar class[cite: 6].
* **b. Sebuah method penjumlahan di dalam class BasicMath yang juga digunakan di class Algebra:**
  * **Access Modifier Terbaik:** `public` atau `protected`. Jika class `Algebra` berada di package yang sama, *default* (package-private) atau `protected` sudah cukup; namun jika di package berbeda, `public` adalah pilihan terbaik agar dapat diakses lintas package[cite: 6].