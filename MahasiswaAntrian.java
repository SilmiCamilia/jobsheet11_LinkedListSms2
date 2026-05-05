public class MahasiswaAntrian {
    String nim;
    String nama;
    String kelas;
    double ipk;
    int nomorAntrian;

    public MahasiswaAntrian() {}

    public MahasiswaAntrian(int nomor, String nm, String name, String kls, double ip) {
        this.nomorAntrian = nomor;
        this.nim = nm;
        this.nama = name;
        this.kelas = kls;
        this.ipk = ip;
    }

    public void tampilInformasi() {
        System.out.printf("[No.%d] %-10s %-12s %-5s IPK: %.1f%n",
                nomorAntrian, nama, nim, kelas, ipk);
    }
}