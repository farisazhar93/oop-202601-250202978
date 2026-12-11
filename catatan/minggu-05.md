# Catatan Minggu 05: Abstraction

## Yang saya kerjakan

Di Aset saya isi bisaDipinjam() (true hanya jika status TERSEDIA dan kondisi bukan RUSAK_BERAT), lalu mengubah Aset menjadi abstract class. Setelah itu saya mengimplementasikan interface AturanDenda dalam dua kelas. DendaFlat langsung memakai aset.hitungDenda(hari). DendaProgresif memakai rumus yang saya buat sendiri, yaitu sampai 3 hari terlambat sama dengan denda flat, dan setelah itu tiap hari tambahan dikenai setengah dari tarif flat.

## Keputusan desain
Rumus progresif: hitung = flat(h) + flat(h - 3) / 2 untuk h > 3, dan flat(h) untuk h <= 3. Rumus ini memenuhi aturan tes: 0 hari = 0, tidak pernah lebih murah dari flat, tidak pernah turun saat hari bertambah, dan pada hari ke-30 lebih mahal dari flat. Batas 3 hari saya simpan sebagai konstanta BATAS_NORMAL supaya mudah diubah. Keputusan ini perlu saya catat juga di docs/asumsi.md.
Kenapa Aset berupa abstract class dan AturanDenda berupa interface: Aset punya keadaan bersama (kode, nama, status, kondisi) dan kode yang dipakai ulang oleh semua jenis aset, jadi cocok jadi abstract class. AturanDenda hanyalah kontrak perilaku tanpa keadaan, dan aturan dendanya bisa saya tukar (flat atau progresif) tanpa mengubah kelas asetnya.
DendaProgresif saya buat dengan memanggil aset.hitungDenda(...), bukan mengulang perkalian multiplier. Jadi kalau multiplier suatu jenis aset berubah, aturan progresif ikut benar dengan sendirinya.
Dengan Aset abstrak, objek Aset tidak bisa dibuat langsung, hanya lewat Ruang, Laptop, atau AlatLab. Menurut saya ini memang yang diinginkan karena "aset" secara umum bukan benda nyata.

## Kendala

[ISI: kesulitan yang benar-benar Anda alami, misalnya menentukan rumus progresif yang lolos semua syarat tes, atau tes minggu 2 yang sempat bermasalah setelah Aset jadi abstrak, beserta cara mengatasinya.]

## Penggunaan AI
Alat yang dipakai: Claude
Bagian yang dibantu AI: draf catatan ini. [ISI: tambahkan bisaDipinjam(), DendaFlat, DendaProgresif kalau AI ikut membantu, atau tulis "kode saya tulis sendiri"]
Prompt utama: [ISI: 1-3 prompt yang paling menentukan]
Yang saya ubah atau tolak dari saran AI, dan alasannya: [ISI]
Satu hal yang saya pahami lebih baik sekarang: abstract class dipakai kalau kelas-kelas itu berbagi keadaan dan kode, sedangkan interface dipakai kalau yang dibagi hanya kemampuan atau aturan yang bisa diganti-ganti.