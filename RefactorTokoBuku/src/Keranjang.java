import java.util.ArrayList;
import java.util.List;

public class Keranjang {
    private List<Buku> semuaBuku = new ArrayList<>();
    private List<BisaDikirim> barangDikirim = new ArrayList<>();
    private List<BisaDiunduh> barangDiunduh = new ArrayList<>();

    public void tambah(BukuCetak buku) {
        semuaBuku.add(buku);
        barangDikirim.add(buku);
    }

    public void tambah(BukuDigital buku) {
        semuaBuku.add(buku);
        barangDiunduh.add(buku);
    }

    public void tambah(BukuAudio buku) {
        semuaBuku.add(buku);
        barangDiunduh.add(buku);
    }

    public List<Buku> getSemuaBuku() { return semuaBuku; }
    public List<BisaDikirim> getBarangDikirim() { return barangDikirim; }
    public List<BisaDiunduh> getBarangDiunduh() { return barangDiunduh; }
    public int size() { return semuaBuku.size(); }
}