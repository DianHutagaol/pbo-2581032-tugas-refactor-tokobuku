public class BukuAudio implements Buku, BisaDiunduh {
    private String judul;
    private String penulis;
    private int harga;
    private int durasiMenit;

    public BukuAudio(String judul, String penulis, int harga, int durasiMenit) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
        this.durasiMenit = durasiMenit;
    }

    @Override public String getJudul() { return judul; }
    @Override public String getPenulis() { return penulis; }
    @Override public int getHarga() { return harga; }

    @Override
    public int hargaAkhir() {
        return harga * 90 / 100; // Diskon 10%
    }

    @Override
    public String keterangan() {
        return durasiMenit + " menit, diskon 10%";
    }

    @Override
    public String linkUnduh() {
        String slug = judul.toLowerCase().replace(' ', '-');
        return "https://toko.buku/audio/" + slug;
    }
}