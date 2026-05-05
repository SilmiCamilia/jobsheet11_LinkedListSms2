public class QueueLinkedList {
    private NodeAntrian head; 
    private NodeAntrian tail; 
    private int size;
    private int maxSize;
    private int counterNomor; 
    
    public QueueLinkedList(int maxSize) {
        this.head = null;
        this.tail = null;
        this.size = 0;
        this.maxSize = maxSize;
        this.counterNomor = 1;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public boolean isFull() {
        return size >= maxSize;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
        counterNomor = 1;
        System.out.println("Antrian berhasil dikosongkan");
    }

    public void enqueue(String nim, String nama, String kelas, double ipk) {
        if (isFull()) {
            System.out.println("Antrian penuh, tidak dapat ditambahkan");
            return;
        }
        MahasiswaAntrian mhs = new MahasiswaAntrian(counterNomor++, nim, nama, kelas, ipk);
        NodeAntrian ndBaru = new NodeAntrian(mhs, null);
        if (isEmpty()) {
            head = ndBaru;
            tail = ndBaru;
        } else {
            tail.next = ndBaru;
            tail = ndBaru;
        }
        size++;
        System.out.println("Mahasiswa " + nama + " berhasil ditambahkan");
    }

    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        }
        System.out.print("Memanggil antrian = ");
        head.data.tampilInformasi();
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
    }

    public void peekFront() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.print("Antrian terdepan = ");
            head.data.tampilInformasi();
        }
    }

    public void peekRear() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.print("Antrian paling akhir = ");
            tail.data.tampilInformasi();
        }
    }

    public void jumlahAntrian() {
        System.out.println("Jumlah mahasiswa dalam antrian: " + size);
    }

    public void tampilAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            System.out.println("=== DAFTAR ANTRIAN MAHASISWA ===");
            NodeAntrian tmp = head;
            while (tmp != null) {
                tmp.data.tampilInformasi();
                tmp = tmp.next;
            }
            System.out.println("=================================================");
        }
    }
}