# Catatan Minggu 03: Inheritance

## Yang saya kerjakan

Saya melengkapi tiga subclass dari Aset, yaitu Ruang, Laptop, dan AlatLab. Masing-masing punya field khusus, konstruktor yang memanggil super(kode, nama) lalu memvalidasi inputnya sendiri, getter, dan override getJenis() yang mengembalikan RUANG, LAPTOP, atau ALAT_LAB. Setelah itu saya menjalankan scripts/uji.sh untuk mengecek Minggu03HierarkiTest.

## Keputusan desain
Field kode dan nama tetap di Aset karena dipakai semua jenis aset. Field yang hanya relevan untuk satu jenis ada di subclass: kapasitas (Ruang), spesifikasi dan nomorInventaris (Laptop), laboratorium dan tingkatRisiko (AlatLab). Kalau field itu ditaruh di induk, Ruang akan punya spesifikasi dan Laptop akan punya kapasitas yang tidak bermakna.
Konstruktor subclass memanggil super(...) lebih dulu supaya validasi dari Aset tetap berlaku, baru kemudian memvalidasi field miliknya. Field dibuat final agar objek tidak berubah setelah dibuat.
Contoh inheritance yang kurang tepat dibanding komposisi: status peminjaman (tersedia, dipinjam, rusak). Kalau status dijadikan subclass (misalnya LaptopDipinjam), satu objek tidak bisa berganti status saat program berjalan karena kelasnya sudah tetap. Dengan komposisi, Aset cukup menyimpan objek atau enum status yang bisa diganti. Hal yang sama berlaku untuk aturan denda di minggu 4: kalau tiap jenis aset punya subclass sendiri hanya untuk denda, perubahan aturan berarti mengubah banyak kelas, sedangkan objek kebijakan denda yang dipasang ke aset lebih fleksibel.

## Kendala

[ISI: kesulitan yang benar-benar Anda alami, misalnya menyamakan nama enum atau jenis exception dengan Aset.java, atau tes yang awalnya gagal, dan cara Anda mengatasinya.]

## Penggunaan AI
Alat yang dipakai: Claude
Bagian yang dibantu AI: konstruktor, validasi, getter, dan getJenis() pada Ruang, Laptop, AlatLab; juga draf catatan ini
Prompt utama:
"untuk minggu ketiga disuruh apa ya kalau membutuhkan codingan saya ada ini" (disertai deskripsi tugas)
Skeleton AlatLab, Laptop, dan Ruang yang saya tempel satu per satu untuk dilengkapi
Yang saya ubah atau tolak dari saran AI, dan alasannya: [ISI: misalnya "AI mengasumsikan ..., saya cocokkan dengan Aset.java dan ubah menjadi ..." atau "tidak ada yang saya ubah karena sudah sesuai tes"]
Satu hal yang saya pahami lebih baik sekarang: super(...) harus dipanggil paling awal karena bagian induk objek harus selesai dibangun dulu sebelum subclass menambahkan miliknya. Dari situ saya juga paham kenapa field khusus lebih tepat ditaruh di subclass daripada di induk.