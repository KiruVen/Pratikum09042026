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

public class MainAkunBankEnkapsulasi {

    
    public static void main(String[] args) {
        
        System.out.println("Objek 1 menggunakan constructor 1");
        Scanner input = new Scanner(System.in);

        System.out.print("No Rekening : ");
        String noRek = input.nextLine();

        System.out.print("Nama        : ");
        String nama = input.nextLine();

        AkunBankEnkapsulasi b1 = new AkunBankEnkapsulasi();

        b1.setNoRek(noRek);
        b1.setNamaNasabah(nama);

        System.out.print("\nJumlah Deposit  : ");
        double deposit = input.nextDouble();
        b1.deposit(deposit);

        System.out.print("\nJumlah Withdraw : ");
        double withdraw = input.nextDouble();
        b1.withdraw(withdraw);

        System.out.println("Saldo Sekarang  : " + b1.getSaldo());
    }
}
