String[] days = {"Minggu","Senin","Selasa","Rabu","Kamis","Jumat","Sabtu"};
for (int i = 0; i < 365; i++) {
    System.out.println("Hari ke-" + (i + 1) + ": " + days[i % 7]);
}