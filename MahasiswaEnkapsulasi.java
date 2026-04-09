/*
 Nama    : Muhammad Taufiqillah, NIM :2501082017
 */
package pratikum09042026;

import java.util.Scanner;

public class MahasiswaEnkapsulasi {
    private String nama;
    private String nim;
    private String jurusan;
    private int umur;
    double ipk;
    
    public MahasiswaEnkapsulasi(){
          
    }
    public MahasiswaEnkapsulasi(String nama, String nim){
        this.nama = nama;
        this.nim = nim;
    }
    public MahasiswaEnkapsulasi(String nama, String nim, String jurusan, int umur, double ipk){
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.umur = umur;
        this.ipk = ipk;
    }
    
    public String getnama(){
        return nama;
    }
    public String getnim(){
        return nim;
    }
    public String getjurusan(){
        return jurusan;
    }
    public int getumur(){
        return umur;
    }
    public double getipk(){
        return ipk;
    }
    
    public void setnama(String nama){
        this.nama = nama;
    }
    public void setnim(String nim ){
        this.nim = nim;
    }
    public void setjurusan(String jurusan ){
        this.jurusan = jurusan;
    }
    public void setumur(int umur ){
        this.umur = umur;
    }
    public void setipk(double ipk ){
        this.ipk = ipk;
    }

    void data(){
        System.out.println("Nama        :"+ nama);
        System.out.println("No BP       :"+ nim);
        System.out.println("Jurusan     :"+ jurusan);
        System.out.println("Umur        :"+ umur);
        System.out.println("IPK         :"+ ipk);
        System.out.println("Status      :"+ statuskelulusan());
    }
    public String statuskelulusan() {
        if (ipk >= 2.75) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
}
