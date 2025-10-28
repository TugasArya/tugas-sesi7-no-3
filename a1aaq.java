import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class a1aaq {
    public static void main(String[] args) {
        Queue<String> antrian = new ArrayDeque<>();
        Scanner scanner = new Scanner(System.in);
        int totalLayanan = 0;
        int counter = 1;
        
        while (true) {
            System.out.println("\n=== ANTRIAN BANK ===");
            System.out.println("1. Tambah Nasabah");
            System.out.println("2. Layani Nasabah"); 
            System.out.println("3. Lihat Antrian");
            System.out.println("4. Total Dilayani");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");
            
            int pilih = scanner.nextInt();
            scanner.nextLine();
            
            switch (pilih) {
                case 1:
                    System.out.print("Nama nasabah: ");
                    String nama = scanner.nextLine();
                    String tiket = "A" + String.format("%03d", counter++);
                    antrian.add(tiket + " - " + nama);
                    System.out.println(tiket + " ditambahkan");
                    break;
                    
                case 2:
                    if (antrian.isEmpty()) {
                        System.out.println(" Antrian kosong");
                    } else {
                        String nasabah = antrian.poll();
                        totalLayanan++;
                        System.out.println("Layani: " + nasabah);
                    }
                    break;
                    
                case 3:
                    if (antrian.isEmpty()) {
                        System.out.println("Antrian kosong");
                    } else {
                        System.out.println("\nDaftar Antrian:");
                        int no = 1;
                        for (String n : antrian) {
                            System.out.println(no++ + ". " + n);
                        }
                        System.out.println("Total: " + antrian.size() + " nasabah");
                    }
                    break;
                    
                case 4:
                    System.out.println("Total dilayani: " + totalLayanan);
                    System.out.println("Sedang menunggu: " + antrian.size());
                    break;
                    
                case 5:
                    System.out.println("Terima kasih!");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Pilihan salah!");
            }
        }
    }
}
