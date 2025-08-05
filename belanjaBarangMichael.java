import java.util.Scanner;
public class belanjaBarangMichael {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Masukkan nama barang 1 : ");
        String namaBarang1 = input.nextLine();
        
        System.out.println("Masukkan jumlah barang 1 : ");
        int jumlahBarang1 = input.nextInt();
        
        System.out.println("Masukkan harga per barang 1: ");
        double hargaPerBarang1 = input.nextDouble();

        System.out.println("Masukkan nama barang 2 :");
        String namaBarang2 = input.next();

        System.out.println("Masukkan jumlah barang 2: ");
        int jumlahBarang2 = input.nextInt();

        System.out.println("Masukkan harga per barang 2: ");
        double hargaPerBarang2 = input.nextDouble();
        
    
        
        System.out.println("================");
        System.out.println("Nama Barang 1: " + namaBarang1);
        System.out.println("Jumlah Barang 1: " + jumlahBarang1);
        System.out.println("Harga Per Barang 1: " + hargaPerBarang1);
        System.out.println("Nama Barang 2: " + namaBarang2);
        System.out.println("Jumlah Barang 2: " + jumlahBarang2);
        System.out.println("Harga Per Barang 2: " + hargaPerBarang2);
        
    }
}