package vehicles;

public class Vehicle {
    // Static variables (Soal 1.b)
    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    // Instance variables (Soal 1.b)
    private String chassisNo;
    private String model;

    // Constructor (Soal 1.b)
    public Vehicle(String model) {
        numVehicles++;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;
        System.out.println("Vehicle manufactured");
    }

    // Getter dan Setter untuk instance variables (Soal 1.b)
    public String getChassisNo() {
        return chassisNo;
    }

    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    // Setter tambahan untuk MAKE (Soal 2.a)
    public void setMake(String make) {
        MAKE = make;
    }

    // Method toString (Soal 1.k & 3.g)
    @Override
    public String toString() {
        return "The vehicle is manufactured by: " + MAKE + 
               "\nThe model type is " + model + 
               "\nThe chassis number is " + chassisNo +
               "\nEngine Make: " + Engine.getMake() + 
               "\nEngine Capacity: " + Engine.getCapacity() + "cc";
    }

    // Nested Static Class Engine (Soal 3 & 4)
    public static class Engine extends Vehicle {
        private static final String MAKE = "Predicter";
        private static final int CAPACITY = 1600;

        // Constructor untuk Engine yang memperluas Vehicle (Soal 4.a, b, c)
        public Engine(String model) {
            super(model);
        }

        public static String getMake() {
            return MAKE;
        }

        public static int getCapacity() {
            return CAPACITY;
        }
    }
}
```[cite: 8, 9, 10]

---

### B. Class `TestVehicle.java` (Driver Class)
```java
package vehicles;

public class TestVehicle {
    public static void main(String[] args) {
        // Soal 1.c, h, i: Mengakses static variable dan instance variable
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        // Membuat vehicle pertama (Soal 1.f, g)
        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println("The vehicle is manufactured by: " + Vehicle.MAKE);
        System.out.println("The model type is " + vehicle1.getModel());
        System.out.println("The chassis number is " + vehicle1.getChassisNo());

        // Membuat vehicle kedua (Soal 1.j)
        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println("The vehicle is manufactured by: " + Vehicle.MAKE);
        System.out.println("The model type is " + vehicle2.getModel());
        System.out.println("The chassis number is " + vehicle2.getChassisNo());

        // Soal 2.a, b: Mengubah static variable via instance dan menampilkan toString
        vehicle2.setMake("Seer");
        System.out.println("\n--- Setelah mengubah MAKE menggunakan vehicle2 ---");
        System.out.println("Vehicle 1:\n" + vehicle1.toString());
        System.out.println("\nVehicle 2:\n" + vehicle2.toString());

        // Reset MAKE kembali ke Augur agar sesuai urutan output latihan jika diperlukan
        vehicle1.setMake("Augur");

        // Soal 4.d, e: Membuat object Engine (inner static class yang extends Vehicle)
        Vehicle.Engine vehicle3 = new Vehicle.Engine("Fortune");
        System.out.println("\nVehicle number " + vehicle3.getChassisNo() + 
                           " is a " + vehicle3.getModel() + 
                           " model and has an engine capacity of " + Vehicle.Engine.getCapacity() + "cc");

        // Tampilkan total jumlah mobil yang diproduksi (Soal 1.m)
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);
    }
}
```[cite: 8, 9, 10]