package id.ac.upb.asetpinjam.minggu01;

import id.ac.upb.asetpinjam.config.Varian;

/** Minggu 1, gaya PROSEDURAL: hanya fungsi statis dan data primitif. */
public final class HelloProsedural {

    private HelloProsedural() {
    }

    /**
     * Mengembalikan sapaan yang memuat Aset-Pinjam,
     * nama, dan NIM.
     */
    public static String sapa(String nama, String nim) {
        return "Halo, Selamat Malam Aset-Pinjam, saya "
                + nama + " (" + nim + ")";
    }

    public static void main(String[] args) {
        Varian v = Varian.aktif();
        System.out.println(sapa(v.nama, v.nim));
    }
}