public class HewanStruktural {
    public static void main(String[] args) {
        String nama, nama2, nama3, nama4, nama5, nama6, nama7, nama8, nama9, nama10, warna, warna2, warna3, warna4, warna5, warna6, warna7, warna8, warna9, warna10,
        habitat, habitat2,habitat3, habitat4, habitat5, habitat6, habitat7, habitat8, habitat9, habitat10, makanan, makanan2, makanan3, makanan4, makanan5, makanan6, makanan7, makanan8, makanan9, makanan10;
        int jumlah, jumlah2,jumlah3, jumlah4, jumlah5, jumlah6, jumlah7, jumlah8, jumlah9, jumlah10;

        nama = "Kucing";
        warna = "Kuning dan putih";
        habitat = "Didarat";
        makanan = "karnivora";
        jumlah = 3;
        
        nama2 = "Kelinci";
        warna2 = "Putih";
        habitat2 = "Didarat";
        makanan2 = "Herbivora";
        jumlah2 = 7;

        nama3 = "Sapi";
        warna3 = "Cokelat";
        habitat3 = "Didarat";
        jumlah3 = 4;

        nama4 = "Kuda";
        warna4 = "Putih";
        habitat4 = "Didarat";
        makanan4 = "Herbivora";
        jumlah4 = 3;

        nama5 = "Kambing";
        warna5 = "Hitam";
        habitat5 = "Didarat";
        makanan5 = "Herbivora";
        jumlah5 = 8;

        nama6 = "Elang";
        warna6 = "Kuning dan Putih";
        habitat6 = "Diudara";
        makanan6 = "Karnivora";
        jumlah6 = 8;

        nama7 = "Hiu";
        warna7 = "Abu-abu";
        habitat7 = "Dilaut";
        makanan7 = "Karnivora";
        jumlah7 = 3;

        nama8 = "Singa";
        warna8 = "Putih";
        habitat8 = "Didarat";
        makanan8 = "Karnivora";
        jumlah8 = 5;

        nama9 = "Ayam";
        warna9 = "Kuning";
        habitat9 = "Didarat";
        makanan9 = "Omnivora";
        jumlah9 = 10;

        nama10 = "Monyet";
        warna10 = "Cokelat";
        habitat10 = "Didarat";
        makanan10 = "Omnivora";
        jumlah10 = 5;

        jumlah = tambahkanJumlah(jumlah, 10);
        jumlah2 = kurangiJumlah(jumlah2, 3);
        jumlah3 = kurangiJumlah(jumlah3, 2);
        jumlah4 = tambahkanJumlah(jumlah4, 1);
        jumlah5 = kurangiJumlah(jumlah5, 4);
        jumlah6 = tambahkanJumlah(jumlah6, 3);
        jumlah7 = kurangiJumlah(jumlah7, 2);
        jumlah8 = kurangiJumlah(jumlah8, 3);
        jumlah9 = tambahkanJumlah(jumlah9, 8);
        jumlah10 = tambahkanJumlah(jumlah10, 5);
        

        System.out.println("Nama " + "hewan:"  + nama);
        System.out.println("Jumlah "+ nama + ":" + jumlah);
        System.out.println("Warna " + nama + ":" + warna);
        System.out.println("Habitat " + nama + ":" + habitat);
        
        System.out.println("\nNama " + "hewan:"  + nama2);
        System.out.println("Jumlah "+ nama2 + ":" + jumlah2);
        System.out.println("Warna " + nama2 + ":" + warna2 );
        System.out.println("Habitat " + nama2 + ":" + habitat2);

        System.out.println("\nNama " + "hewan:"  + nama3);
        System.out.println("Jumlah "+ nama3 + ":" + jumlah3);
        System.out.println("Warna " + nama3 + ":" + warna3 );
        System.out.println("Habitat " + nama3 + ":" + habitat3);

        System.out.println("\nNama " + "hewan:"  + nama4);
        System.out.println("Jumlah "+ nama4 + ":" + jumlah4);
        System.out.println("Warna " + nama4 + ":" + warna4 );
        System.out.println("Habitat " + nama4 + ":" + habitat4);

        System.out.println("\nNama " + "hewan:"  + nama5);
        System.out.println("Jumlah "+ nama5 + ":" + jumlah5);
        System.out.println("Warna " + nama5 + ":" + warna5 );
        System.out.println("Habitat " + nama5 + ":" + habitat5);

        System.out.println("\nNama " + "hewan:"  + nama6);
        System.out.println("Jumlah "+ nama6 + ":" + jumlah6);
        System.out.println("Warna " + nama6 + ":" + warna6 );
        System.out.println("Habitat " + nama6 + ":" + habitat6);

        System.out.println("\nNama " + "hewan:"  + nama7);
        System.out.println("Jumlah "+ nama7 + ":" + jumlah7);
        System.out.println("Warna " + nama7 + ":" + warna7 );
        System.out.println("Habitat " + nama7 + ":" + habitat7);

        System.out.println("\nNama " + "hewan:"  + nama8);
        System.out.println("Jumlah "+ nama8 + ":" + jumlah8);
        System.out.println("Warna " + nama8 + ":" + warna8 );
        System.out.println("Habitat " + nama8 + ":" + habitat8);

        System.out.println("\nNama " + "hewan:"  + nama9);
        System.out.println("Jumlah "+ nama9 + ":" + jumlah9);
        System.out.println("Warna " + nama9 + ":" + warna9 );
        System.out.println("Habitat " + nama9 + ":" + habitat9);

        System.out.println("\nNama " + "hewan:"  + nama10);
        System.out.println("Jumlah "+ nama10 + ":" + jumlah10);
        System.out.println("Warna " + nama10 + ":" + warna10 );
        System.out.println("Habitat " + nama10 + ":" + habitat10);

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
