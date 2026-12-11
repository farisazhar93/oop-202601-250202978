package id.ac.upb.asetpinjam.minggu01;

import id.ac.upb.asetpinjam.config.Varian;
import java.util.function.Function;

/** Minggu 1, gaya FUNGSIONAL: menggunakan lambda. */
public final class HelloFungsional {

    private HelloFungsional() {
    }

    /**
     * Mengembalikan fungsi yang menerima nama
     * dan menghasilkan sapaan berisi Aset-Pinjam,
     * nama, dan NIM.
     */
    public static Function<String, String> pembuatSapaan(String nim) {
        return nama -> "Halo, Selamat Malam Aset-Pinjam, saya "
                + nama + " (" + nim + ")";
    }

    public static void main(String[] args) {
        Varian v = Varian.aktif();
        System.out.println(pembuatSapaan(v.nim).apply(v.nama));
    }
}