# Catatan Minggu 04: Polymorphism

## Yang saya kerjakan

Minggu ini saya mengisi hitungDenda(int) di tiap subclass Aset dan membuat dua versi cari(...) di KatalogAset. Denda dihitung dari jumlah hari terlambat, dikali multiplier jenis aset (Ruang 1x, Laptop 2x, AlatLab 4x), dikali tarif dasar dari Varian.aktif().dendaPerHari. Untuk NIM saya, tarif dasarnya Rp2.500 per hari. Hari negatif ditolak dengan IllegalArgumentException, dan 0 hari menghasilkan 0 secara otomatis. Pencarian di katalog mencocokkan nama tanpa membedakan huruf besar atau kecil.

## Keputusan desain
Multiplier saya taruh di masing-masing subclass, bukan di Aset dengan if/switch berdasarkan jenis. Dengan begitu pemanggil cukup menulis aset.hitungDenda(hari) tanpa peduli aset itu apa, dan Java memilih versi yang tepat saat program berjalan (dynamic binding). Kalau suatu hari ada jenis aset baru, saya tinggal membuat subclass baru tanpa mengubah kode yang sudah ada.
cari(kata, jenis) saya buat dengan memanggil cari(kata) lalu menyaring hasilnya berdasarkan getJenis(). Dengan cara ini aturan pencocokan nama hanya ada di satu tempat, jadi tidak ada dua salinan logika yang bisa tidak sinkron.
Pencarian dilakukan dengan mengubah kata kunci dan nama aset ke huruf kecil (toLowerCase()) lalu memakai contains.
Pembeda overloading dan overriding menurut saya: cari(String) dan cari(String, JenisAset) adalah overloading, yaitu nama sama dengan daftar parameter berbeda, dan dipilih compiler saat kompilasi. hitungDenda di subclass adalah overriding, yaitu tanda tangan sama dengan isi berbeda, dan dipilih saat program berjalan berdasarkan objek aslinya.
## Kendala

[ISI: kesulitan yang benar-benar Anda alami, misalnya menemukan cara membaca tarif dari Varian, urutan perkalian dan tipe long, atau tes yang gagal, beserta cara mengatasinya.]

## Penggunaan AI
Alat yang dipakai: Claude
Bagian yang dibantu AI: draf catatan ini. [ISI: tambahkan hitungDenda dan cari(...) kalau AI ikut membantu, atau tulis "kode saya tulis sendiri"]
Prompt utama: [ISI: 1-3 prompt yang paling menentukan]
Yang saya ubah atau tolak dari saran AI, dan alasannya: [ISI]
Satu hal yang saya pahami lebih baik sekarang: polimorfisme membuat kode pemanggil tidak perlu tahu jenis objeknya. Satu baris aset.hitungDenda(hari) bisa menghasilkan hitungan yang berbeda untuk Ruang, Laptop, dan AlatLab, tergantung objek aslinya.