
package model;

public class BarangATK extends Barang {

    private String jenisATK;

    public BarangATK(String kode, String nama, int stok,
                     double harga, String jenisATK) {
        super(kode, nama, stok, harga);
        this.jenisATK = jenisATK;
    }

    public String getJenisATK() {
        return jenisATK;
    }

    public void setJenisATK(String jenisATK) {
        this.jenisATK = jenisATK;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis ATK: " + jenisATK);
    }
}
