/*
 Nama    : Muhammad Taufiqillah, NIM :2501082017
 */
package pratikum09042026;

import java.util.Scanner;

public class MainMahasiswaEnkapsulasi {

    public static void main(String[] args) {
        
        System.out.println("Objek 1 menggunakan constructor 1");
        MahasiswaEnkapsulasi mhs1 = new MahasiswaEnkapsulasi();
        
        mhs1.setnama ("Muhammad Taufiqillah");
        mhs1.setnim ("2501082017");
        mhs1.setjurusan ("Teknologi Informasi");
        mhs1.setumur (19);
        mhs1.setipk (3.5);
        
        mhs1.data();
        
        System.out.println("\nObjek 2 menggunakan constructor 2");
        MahasiswaEnkapsulasi mhs2 = new MahasiswaEnkapsulasi("King Geprek","2501082019","Teknologi Informasi",20,2.0);
        mhs2.data();
        
        System.out.println("\nObjek 3 menggunakan constructor 3");
        Scanner input =  new Scanner(System.in);
        
        System.out.println("Nama            : ");
        String nama = input.nextLine();
        
        System.out.println("NIM             : ");
        String nim = input.nextLine();
        
        System.out.println("Jurusan         : ");
        String jurusan = input.nextLine();
        
        System.out.println("Umur            :");
        int umur = input.nextInt();
        
        System.out.println("Nilai IPK       :");
        double ipk = input.nextDouble();
        
        MahasiswaEnkapsulasi mhs3 = new MahasiswaEnkapsulasi (nama, nim, jurusan, umur, ipk);
        mhs3.data();
        
    }
    
}
