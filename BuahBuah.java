import java.util.Scanner;

public class BuahBuah {public static void main(String[] args) {
    int anggur=12,kiwi =19;
    double hargaanggur=14500,hargakiwi=10500;
    double total,bayar,kembalian;


    total=(anggur*hargaanggur)+(kiwi*hargakiwi);
    System.out.println("jumlah anggur yang di beli:"+anggur+"dan kiwi yang dibeli"+kiwi);
    System.out.println("Total pembayaran"+total);
    Scanner input=new Scanner(System.in);
    System.out.println("masukkkan pembayaran:");
    bayar=input.nextDouble();
kembalian=bayar-total;
System.out.println("kembalian anda:"+kembalian);
    
}
    
}
