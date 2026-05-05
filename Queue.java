import java.util.Scanner;

public class Queue {
    static Scanner angtri = new Scanner(System.in);
    static QueueLinkedList antrian = new QueueLinkedList(10);
 
    public static void main(String[] args) {
        int pilihan;
        System.out.println("  SISTEM ANTRIAN MAHASISWA");
        System.out.println("=================================================");
 
        do {
            tampilMenu();
            System.out.print("Pilihan = ");
            pilihan = angtri.nextInt();
            angtri.nextLine(); 
            System.out.println();
 
            switch (pilihan) {
                case 1:
                    daftarMahasiswa();
                    break;
                case 2:
                    antrian.dequeue();
                    break;
                case 3:
                    antrian.tampilAntrian();
                    break;
                case 4:
                    antrian.peekFront();
                    break;
                case 5:
                    antrian.peekRear();
                    break;
                case 6:
                    antrian.jumlahAntrian();
                    break;
                case 7:
                    cekStatus();
                    break;
                case 8:
                    antrian.clear();
                    break;
                case 0:
                    System.out.println("Program telah selesai");
                    break;
                default:
                    System.out.println("Pilihan tidak ditemukan");
            }
            System.out.println();
        } while (pilihan!= 0);
 
    }
 
    static void tampilMenu() {
        System.out.println("=== MENU ===");
        System.out.println("1. Daftar Antrian (Tambah Mahasiswa)");
        System.out.println("2. Panggil Antrian (Dequeue)");
        System.out.println("3. Tampilkan Semua Antrian");
        System.out.println("4. Tampilkan Antrian Terdepan");
        System.out.println("5. Tampilkan Antrian Paling Akhir");
        System.out.println("6. Jumlah Mahasiswa dalam Antrian");
        System.out.println("7. Cek Status Antrian (Kosong/Penuh)");
        System.out.println("8. Kosongkan Antrian");
        System.out.println("0. Keluar");
    }
 
    static void daftarMahasiswa() {
        System.out.println("=== Pendaftaran Antrian ===");
        System.out.print("NIM     = ");
        String nim = angtri.nextLine();
        System.out.print("Nama    = ");
        String nama = angtri.nextLine();
        System.out.print("Kelas   = ");
        String kelas = angtri.nextLine();
        System.out.print("IPK     = ");
        double ipk = angtri.nextDouble();
        angtri.nextLine();
        antrian.enqueue(nim, nama, kelas, ipk);
    }
 
    static void cekStatus() {
        if (antrian.isEmpty()) {
            System.out.println("ANTRIAN KOSONG");
        } else if (antrian.isFull()) {
            System.out.println("ANTRIAN PENUH");
        } else {
            System.out.println("ANTRIAN TERSEDIA");
        }
    }
}

