/*
 Nama    : Muhammad Taufiqillah, NIM :2501082017
 */
package pratikum09042026;

import java.util.Scanner;

public class PersegiPanjangEnkapsulasi {
    private int panjang;
    private int lebar;
    private static int JumlahObjek = 0;
        
    public PersegiPanjangEnkapsulasi(){
        panjang = 0;
        lebar = 0;
        JumlahObjek++;
    }
    
    public PersegiPanjangEnkapsulasi(int panjangBaru, int lebarBaru){
        this.panjang = panjangBaru;
        this.lebar = lebarBaru;
        JumlahObjek++;
    }
    
    public void setpanjang(int panjangBaru){
        this.panjang = panjangBaru;
    }
    public int getpanjang() {
        return panjang;
    }
    
    public void setlebar(int lebarBaru){
        this.lebar = lebarBaru;
    }
    public int getlebar(){
        return lebar;
    }
    
    public static int getJumlahObjek() {
        return JumlahObjek;
    }
    
    public int getLuas() {
        return panjang * lebar;
    }
    public int getKeliling() {
        return 2 * (panjang + lebar);
    }
    
    public void TampilanData(){
        System.out.println("Panjang Persegi Panjang ="+panjang);
        System.out.println("lebar Persegi Panjang   ="+lebar);
        System.out.println("Keliling Persegi Panjang="+getLuas());
        System.out.println("Luas Persegi Panjang    ="+getKeliling());
    }
}

