public class DiskonHelper {

    // Menghitung harga akhir dan penghematan
    public double hitungHargaAkhir(double hargaAsli, double persenDiskon, double tambahanKupon) {
        double totalDiskon = persenDiskon + tambahanKupon;
        if (totalDiskon > 100) totalDiskon = 100; // Maksimal 100%
        return hargaAsli - (hargaAsli * totalDiskon / 100);
    }

    public double hitungPenghematan(double hargaAsli, double hargaAkhir) {
        return hargaAsli - hargaAkhir;
    }

    // Validasi kode kupon (contoh sederhana)
    public double cekKupon(String kode) {
        switch (kode.toUpperCase()) {
            case "HEMAT10": return 10.0;
            case "DISKON5": return 5.0;
            case "SUPER50": return 50.0;
            default: return 0.0;
        }
    }
}