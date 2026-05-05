2.1.2

1. Karena sll.print() dipanggil sebelum data apapun dimasukkan. Linked list masih kosong (head = null), jadi program langsung cetak pesan "Linked list kosong"

2. temp dipakai sebagai 'jari penunjuk sementara' untuk berjalan dari node ke node berikutnya. Tujuannya supaya head tidak ikut bergeser — kalau head bergeser, data di awal list akan hilang. Jadi temp dipakai untuk jalan-jalan, sedangkan head tetap diam di tempat

3. Tambahkan Scanner untuk membaca input pengguna, lalu masukkan ke linked list lewat addLast():

2.2.3

1. Supaya loop berhenti begitu node yang mau dihapus sudah ketemu dan dihapus. Kalau tidak pakai break, loop akan terus jalan ke node berikutnya padahal pekerjaannya sudah selesai bisa crash atau malah hapus node yang salah

2. 1. Ini cara menghapus node: node sebelumnya langsung "melompati" node yang mau dihapus dan nyambung ke node sesudahnya. Node yang dihapus jadi tidak terhubung lagi ke list

2. 2. Ini mengecek: apakah node yang baru dihapus tadi adalah node terakhir? Kalau iya, maka tail harus diperbarui ke node sebelumnya. Tanpa ini tail masih menunjuk ke node yang sudah dihapus dan addLast() akan error