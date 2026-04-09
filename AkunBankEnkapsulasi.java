/*
 Nama    : Muhammad Taufiqillah, NIM :2501082017
        -----------------------------------------
        |      BankAccountEnkapsulasi           |
        -----------------------------------------
        | - noRekening : String                 |
        | - namaNasabah : String                |
        | - saldo : double = 1000000            |
        -----------------------------------------
        | + BankAccountEnkapsulasi()            |
        | + setNoRekening(String) : void        |
        | + setNamaNasabah(String) : void       |
        | + getNoRekening() : String            |
        | + getNamaNasabah() : String           |
        | + getSaldo() : double                 |
        | + deposit(double) : void              |
        | + withdraw(double) : void             |
        | + tampilData() : void                 |
        -----------------------------------------
 */
package pratikum09042026;

import java.util.Scanner;

public class AkunBankEnkapsulasi {
    private String NoRek;
    private String NamaNasabah;
    private double saldo = 1000000;
    
    public AkunBankEnkapsulasi(){
        
    }

    public AkunBankEnkapsulasi(String NoRek, String NamaMasabah){
       this.NoRek = NoRek;
      this.NamaNasabah = NamaMasabah;
    }

    public void setNoRek(String NoRek) {
          this.NoRek = NoRek;
    }
    public void setNamaNasabah(String NamaMasabah) {
    this.NamaNasabah = NamaNasabah;
    }
    
    public String getNoRek(){
        return NoRek;
    }
    public String getNamaMasabah(){
        return NamaNasabah;
    }
    public double getSaldo(){
        return saldo;
    }
    
    public void deposit(double jumlah) {
        saldo += jumlah;
        System.out.println("Saldo setelah deposit = " + saldo);
    }
    
    public void withdraw(double jumlah) {
        if (saldo >= jumlah) {
            saldo -= jumlah;
            System.out.println("Saldo setelah withdraw = " + saldo);
        } else {
            System.out.println("Saldo tidak cukup");
        }
    }
    public void tampilData() {
        System.out.println("No Rekening : " + NoRek);
        System.out.println("Nama        : " + NamaNasabah);
        System.out.println("Saldo Awal  : " + saldo);
    }
}

    
    
