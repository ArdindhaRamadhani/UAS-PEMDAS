import.java.util.Scanner;

public class uas {
    public static void main(String[] args) {
        Scanner arin = new Scanner(System.in);

       System.out.println("Nama Penyewa");
       System.out.println("Jenis Kendaraan mobil,motor,minibus");
       System.out.println("Jumlah hari sewa");
       
       int pilihan = arin.nextInt();

       switch (pilihan) {
            
            case 1 :
                namaPelanggan = mobil * jumlahHari;
                System.out.println("Rp.250.000: " + jumlahHari);
                break;
            case 2 :
                namaPelanggan = motor * jumlahHari;
                System.out.println("Rp.75.000: " + jumlahHari);
                break;
            case 3 : 
                namaPelanggan = minibus * jumlahHari;
                System.out.println("Rp400.000: " + jumlahHari);
                break;
            case 4 :
                namaPelanggan = jenisKendaraan * => 3;
                namaPelanggan = hasil * 0.15
                System.out.println("hasil diskon: " + jumlahHari);
                break;

        
            default:
                break;
        }

         int pilihan = arin.nextInt();
         arin.nextLine(); 

         String[] namaPelanggan = new  String[5];
         String[] jenisKendaraan = new String[5];
         int[] jumlahHari = new int[5];

         boolean sudahInput = false;
         boolean ulang = true;

         while (ulang) { 
          System.out.println("1.Mencatat Penyewaan Kendaraan");
          System.out.println("2.Menampilkan Seluruh Data Penyewaan");
          System.out.println("3.Menampilkan Ringkasan Rental");
          System.out.println("4.Keluar dari Program");
          System.err.print("pilih menu 1-4: ");
         }

        if (pilihan == 1) {
                inputData(namaPelanggan, jenisKendaraan, jumlahHari); 
                sudahInput = true;

            } else if (pilihan == 2) {
                if (sudahInput) {
                    tampilData(namaPelanggan, jenisKendaraan, jumlahHari); 
                } else {
                    tampilData(); 
                }

            } else if (pilihan == 3) {
                if (sudahInput) {
                    tampilanRingkasan( mobil, motor, minibus); 
                } else {
                    System.out.println("menampilkan ringkasan rental");
                }

            } else if (pilihan == 4) {
                System.out.println("keluar dari program");
                break;

            } else {
                System.out.println("Pilihan menu tidak valid.");
            }

            System.out.print("\nApakah ingin mengulang program? (ya/tidak): ");
            String jawab = arin.nextLine();
            if (!jawab.equalsIgnoreCase("ya")) {
                ulang = false;
            }


        arin.close();
        System.out.println("Terima kasih telah menggunakan program.");
    }
}
