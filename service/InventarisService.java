
package service;

import java.util.ArrayList;
import model.Barang;

public class InventarisService {

    private ArrayList<Barang> daftarBarang = new ArrayList<>();

    public void tambahBarang(Barang barang) {
        daftarBarang.add(barang);
    }

    public ArrayList<Barang> getDaftarBarang() {
        return daftarBarang;
    }

    public boolean hapusBarang(String kode) {
        for (int i = 0; i < daftarBarang.size(); i++) {
            if (daftarBarang.get(i).getKode().equalsIgnoreCase(kode)) {
                daftarBarang.remove(i);
                return true;
            }
        }
        return false;
    }

    public Barang cariBarang(String kode) {
        for (Barang barang : daftarBarang) {
            if (barang.getKode().equalsIgnoreCase(kode)) {
                return barang;
            }
        }
        return null;
    }

    public int hitungTotalStok() {
        int total = 0;

        for (Barang barang : daftarBarang) {
            total += barang.getStok();
        }

        return total;
    }
}
