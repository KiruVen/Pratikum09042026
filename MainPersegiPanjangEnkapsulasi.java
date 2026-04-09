/*
 Nama    : Muhammad Taufiqillah, NIM :2501082017
 */
package pratikum09042026;

import java.util.Scanner;

public class MainPersegiPanjangEnkapsulasi {

    public static void main(String[] args) {
        
        System.out.println("Jumlah Objek = "+PersegiPanjangEnkapsulasi.getJumlahObjek());
        
        PersegiPanjangEnkapsulasi pp1= new PersegiPanjangEnkapsulasi();
        pp1.setpanjang(10);
        pp1.setlebar(7);
        
        System.out.println("Objek 1 menggunakan constructor 1");
        System.out.println("Akses Method dalam main class");
        System.out.println("Luas Persegi Panjang    ="+pp1.getLuas());
        System.out.println("Keliling                ="+pp1.getKeliling());
        
        System.out.println("");
        pp1.TampilanData();
        
        System.out.println("\nObjek 2 menggunakan constructor 2");
        PersegiPanjangEnkapsulasi pp2 = new PersegiPanjangEnkapsulasi(19,10);
        
        System.out.println("Akses Method dalam main class");
        System.out.println("Luas Persegi Panjang    ="+pp2.getLuas());
        System.out.println("Keliling                ="+pp2.getKeliling());
        
        System.out.println("");
        pp2.TampilanData();
        
        System.out.println("\nObjek 3 menggunakan constructor 3");
        System.out.println("Panjang dan lebar input user");
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan Panjang   =");
        int pjg = input.nextInt();
        
        System.out.print("Masukan Lebar     =");
        int lbr = input.nextInt();
        
        PersegiPanjangEnkapsulasi pp3 =  new PersegiPanjangEnkapsulasi(pjg,lbr);
        pp3.TampilanData();

        System.out.println("Jumlah Objek = "+PersegiPanjangEnkapsulasi.getJumlahObjek());
    }
    
}

