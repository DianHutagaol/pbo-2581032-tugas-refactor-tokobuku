public class BukuCetak implements Buku, BisaDikirim {
    private String judul;
    private String penulis;
    private int harga;
    private int beratGram;

    public BukuCetak(String judul, String penulis, int harga, int beratGram) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
        this.beratGram = beratGram;
    }

    @Override public String getJudul() { return judul; }
    @Override public String getPenulis() { return penulis; }
    @Override public int getHarga() { return harga; }
    @Override public int getBeratGram() { return beratGram; }

    @Override
    public int hitungOngkir() {
        int kelipatan = (beratGram + 499) / 500;
        return kelipatan * 5000;
    }

    @Override
    public int hargaAkhir() {
        return harga + hitungOngkir();
    }

    @Override
    public String keterangan() {
        return beratGram + " gram, ongkir " + String.format("Rp%,d", hitungOngkir()).replace(',', '.');
    }
}