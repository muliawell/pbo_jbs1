public class Hewan {
    public static void main(String[] args) {
        String nama, nama2, warna, warna2, habitat, habitat2;
        int jumlah, jumlah2;

        nama = "Kucing";
        warna = "Kuning dan putih";
        habitat = "Didarat";
        jumlah = 3;
        
        nama2 = "Kelinci";
        warna2 = "Putih";
        habitat2 = "Didarat";
        jumlah2 = 2;

        jumlah = tambahkanJumlah(jumlah, 10);
        jumlah2 = kurangiJumlah(jumlah2, 1);

        System.out.println("Nama " + "hewan:"  + nama);
        System.out.println("Jumlah "+ nama + ":" + jumlah);
        System.out.println("Warna " + nama + ":" + warna);
        System.out.println("Habitat " + nama + ":" + habitat);
        
        System.out.println("\nNama " + "hewan:"  + nama2);
        System.out.println("Jumlah "+ nama2 + ":" + jumlah2);
        System.out.println("Warna " + nama2 + ":" + warna2 );
        System.out.println("Habitat " + nama + ":" + habitat2);

    }
    public static int tambahkanJumlah(int jumlah, int increment)
    {
        jumlah += increment;

        return jumlah;
    }

    public static int kurangiJumlah(int jumlah, int decrement)
    {
        jumlah -= decrement;
        return jumlah;
    }

}