# Catatan Minggu 02: Struktur OOP: Class, Object, Encapsulation

## Yang saya kerjakan

Minggu ini saya melengkapi kelas Aset. Isinya empat field private (kode, nama, status, kondisi), konstruktor, getter, dan setter. Status awalnya TERSEDIA dan kondisi awalnya BAIK. Semua input yang tidak masuk akal ditolak dengan IllegalArgumentException, jadi objek Aset tidak bisa berada dalam keadaan setengah jadi. Hasilnya saya cek lewat Minggu02AsetTest.

## Keputusan desain
kode saya buat final dan tidak saya beri setter, karena di aturan minggu ini kode adalah identitas aset dan tidak boleh berubah setelah dibuat. nama, status, dan kondisi boleh berubah, jadi ketiganya punya setter.
Validasi di setter saya samakan dengan validasi di konstruktor (nama tidak boleh null atau kosong, status dan kondisi tidak boleh null). Tujuannya supaya tidak ada jalan lain untuk memasukkan nilai yang salah setelah objek jadi.
Kode tidak saya normalisasi (tanpa trim dan tanpa huruf besar), jadi "R-01" dan "r-01" dianggap dua kode berbeda. Alasannya sederhana: dokumen minggu ini tidak mewajibkan, dan saya tidak mau menambah aturan yang tidak diminta. Kalau nanti dibutuhkan, tempatnya di konstruktor Aset.
Validasi nama di Aset memakai isEmpty(), jadi nama yang isinya cuma spasi masih lolos. Di subclass (minggu 3) saya pakai isBlank(). Ini belum seragam dan perlu saya rapikan kalau ada waktu.


## Kendala
[ISI: kesulitan yang benar-benar Anda alami minggu ini dan cara mengatasinya, misalnya soal membuat field final, urutan validasi di konstruktor, atau tes yang awalnya gagal.]

## Penggunaan AI
Alat yang dipakai: Claude
Bagian yang dibantu AI: draf catatan ini. [ISI: tambahkan bagian kode (konstruktor, setter, dll.) kalau AI ikut membantu, atau tulis "kode saya tulis sendiri"]
Prompt utama: [ISI: 1-3 prompt yang paling menentukan]
Yang saya ubah atau tolak dari saran AI, dan alasannya: [ISI]
Satu hal yang saya pahami lebih baik sekarang: enkapsulasi bukan sekadar membuat field private. Intinya semua jalan masuk ke data (konstruktor dan setter) harus lewat validasi, supaya objek selalu dalam keadaan valid.