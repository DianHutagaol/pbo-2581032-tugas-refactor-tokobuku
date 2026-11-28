public class BukuDigital implements Buku, BisaDiunduh {
    private String judul;
    private String penulis;
    private int harga;
    private double ukuranMB;

    public BukuDigital(String judul, String penulis, int harga, double ukuranMB) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
        this.ukuranMB = ukuranMB;
    }

    @Override public String getJudul() { return judul; }
    @Override public String getPenulis() { return penulis; }
    @Override public int getHarga() { return harga; }

    @Override
    public int hargaAkhir() {
        return harga * 80 / 100; // Diskon 20%
    }

    @Override
    public String keterangan() {
        return ukuranMB + " MB, diskon 20%";
    }

    @Override
    public String linkUnduh() {
        String slug = judul.toLowerCase().replace(' ', '-');
        return "https://toko.buku/ebook/" + slug;
    }
}