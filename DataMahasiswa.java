import java.util.ArrayList;
import java.util.Scanner;

class Mahasiswa {
    private String nim;
    private String nama;
    private double ipk;
    
    public Mahasiswa(String nim, String nama, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.ipk = ipk;
    }
    
    public String getNim() {
        return nim;
    }
    
    public String getNama() {
        return nama;
    }
    
    public double getIpk() {
        return ipk;
    }
    
    public void tampilkan() {
        System.out.println("NIM  : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("IPK  : " + ipk);
        System.out.println("------------------------");
    }
}

public class DataMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();
        
        System.out.println("=== SISTEM DATA MAHASISWA ===");
        
        while(true) {
            System.out.println("\nMenu:");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Tampilkan Semua Mahasiswa");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            
            int pilihan = input.nextInt();
            input.nextLine(); // consume newline
            
            switch(pilihan) {
                case 1:
                    System.out.print("Masukkan NIM: ");
                    String nim = input.nextLine();
                    
                    System.out.print("Masukkan Nama: ");
                    String nama = input.nextLine();
                    
                    System.out.print("Masukkan IPK: ");
                    double ipk = input.nextDouble();
                    
                    Mahasiswa mhs = new Mahasiswa(nim, nama, ipk);
                    daftarMahasiswa.add(mhs);
                    System.out.println("Data mahasiswa berhasil ditambahkan!");
                    break;
                    
                case 2:
                    if(daftarMahasiswa.isEmpty()) {
                        System.out.println("Belum ada data mahasiswa.");
                    } else {
                        System.out.println("\n=== DAFTAR MAHASISWA ===");
                        for(Mahasiswa m : daftarMahasiswa) {
                            m.tampilkan();
                        }
                    }
                    break;
                    
                case 3:
                    System.out.println("Terima kasih!");
                    input.close();
                    return;
                    
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
}
