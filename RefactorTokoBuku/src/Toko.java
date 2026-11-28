public class Toko {
    private Keranjang keranjang = new Keranjang();
    private final Notifikasi notifikasi;
    private final PenyimpanRiwayat riwayat;

    // DIP: Dependency Injection melalui constructor
    public Toko(Notifikasi notifikasi, PenyimpanRiwayat riwayat) {
        this.notifikasi = notifikasi;
        this.riwayat = riwayat;
    }

    public void tambah(BukuCetak buku) { keranjang.tambah(buku); }
    public void tambah(BukuDigital buku) { keranjang.tambah(buku); }
    public void tambah(BukuAudio buku) { keranjang.tambah(buku); }

    public void checkout(String pelanggan, String alamatEmail, MetodeBayar metode) {
        System.out.println("============ STRUK ===========");
        System.out.println("Pelanggan : " + pelanggan);
        int total = 0;
        for (Buku b : keranjang.getSemuaBuku()) {
            System.out.println(b.getJudul() + " (" + b.getPenulis() + ")");
            System.out.println("  Harga       : " + formatRupiah(b.getHarga()));
            System.out.println("  Keterangan  : " + b.keterangan());
            System.out.println("  Harga akhir : " + formatRupiah(b.hargaAkhir()));
            total += b.hargaAkhir();
        }

        int bayar = metode.totalBayar(total);
        System.out.println("------------------------------------");
        System.out.println("Total belanja : " + formatRupiah(total));
        System.out.println("Metode bayar  : " + metode.getNama());
        System.out.println("Total bayar   : " + formatRupiah(bayar));

        int totalBerat = 0;
        for (BisaDikirim bd : keranjang.getBarangDikirim()) {
            totalBerat += bd.getBeratGram();
        }
        System.out.println("Berat kiriman : " + totalBerat + " gram");

        System.out.println("-------------- LINK UNDUH -----------------");
        for (BisaDiunduh bu : keranjang.getBarangDiunduh()) {
            System.out.println(bu.linkUnduh());
        }
        System.out.println("------------------------------------");

        riwayat.simpan(pelanggan + ";" + keranjang.size() + " buku;" + formatRupiah(bayar));
        notifikasi.kirim(alamatEmail, "Terima kasih " + pelanggan + ", total bayar " + formatRupiah(bayar));
    }

    private String formatRupiah(int angka) {
        return String.format("Rp%,d", angka).replace(',', '.');
    }
}