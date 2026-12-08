
package model;

public class BarangElektronik extends Barang {

    private int garansiBulan;

    public BarangElektronik(String kode, String nama, int stok,
                            double harga, int garansiBulan) {
        super(kode, nama, stok, harga);
        this.garansiBulan = garansiBulan;
    }

    public int getGaransiBulan() {
        return garansiBulan;
    }

    public void setGaransiBulan(int garansiBulan) {
        this.garansiBulan = garansiBulan;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Garansi: " + garansiBulan + " bulan");
    }
}

