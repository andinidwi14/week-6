import java.util.Scanner;

public class LatihanSwitch {
    public static void main(String[] args) {
        
        Scanner ns = new Scanner(System.in); 

        System.out.println("Apakah anda manusia= ");
        String confirm = ns.nextLine();

        if (confirm.toLowerCase().equals("ya")) {
            System.out.println("Menu");
            System.out.println("1. Persegi");
            System.out.println("2. Persegi Panjang" );
            System.out.println("3. Exit");
            System.out.println("MAsukkan Pilihan Anda");
            int pilihan = ns.nextInt();

        switch (pilihan) {
            case 1:
            System.out.println("Menghitung luas Persegi");
            int sisi, luasPersegi;
            System.out.println("Masukkan sisi: ");
            sisi = ns.nextInt();

            luasPersegi = sisi * sisi;

            if (luasPersegi > 1000 && luasPersegi < 2000) {
                System.out.println("Luas Persegi= " + luasPersegi + " Besar");
            } else if (luasPersegi >= 500 && luasPersegi <= 1000) {
                
                System.out.println("Luas persegi= " + luasPersegi + "Sedang");
            } else if (luasPersegi < 500 && luasPersegi > 0) {
                System.out.println("Luas Persegi= " + luasPersegi + "Kecil");
            } else if  (luasPersegi < 0) {
                System.out.println("Ukuran tidak valid");
            } else {
                System.out.println("Luas Persegi sangat besar");
            }
            break;
        case 2:
            System.out.println("Menghitung Persegi Panjang");
            int panjang, lebar, luasPersegiP;
            System.out.println("Masukan panjang: ");
            panjang = ns.nextInt();

            System.out.println("Masukan lebar: ");
            lebar = ns.nextInt();
            
            luasPersegiP = panjang * lebar;
            break;
        case 3:
            break;
        default:
            System.out.println("Inputan Salah");
            break;    


        }
    }else{
        System.out.println("Tidak ada akses");
    }
    }
}