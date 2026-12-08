
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.Barang;
import model.BarangElektronik;
import model.BarangATK;
import service.InventarisService;

public class Dashboard extends JFrame {

    private InventarisService service = new InventarisService();

    private JTextField txtKode = new JTextField();
    private JTextField txtNama = new JTextField();
    private JTextField txtStok = new JTextField();
    private JTextField txtHarga = new JTextField();

    private JComboBox<String> cmbKategori =
            new JComboBox<>(new String[]{"Elektronik", "ATK"});

    private JTextField txtKeterangan = new JTextField();

    private DefaultTableModel modelTabel;
    private JTable tabel;
    private JLabel lblTotalStok;

    public Dashboard() {
        setTitle("Aplikasi Inventaris Barang");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buatTampilan();
    }

    
private void buatTampilan() {
    setLayout(new BorderLayout(10, 10));

    JLabel judul = new JLabel(
            "APLIKASI INVENTARIS BARANG",
            SwingConstants.CENTER
    );
    judul.setFont(new Font("Arial", Font.BOLD, 22));
    judul.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));
    add(judul, BorderLayout.NORTH);

    JPanel panelForm = new JPanel(new GridLayout(0, 2, 8, 8));
    panelForm.setBorder(
            BorderFactory.createTitledBorder("Form Data Barang")
    );

    panelForm.add(new JLabel("Kode Barang"));
    panelForm.add(txtKode);
    panelForm.add(new JLabel("Nama Barang"));
    panelForm.add(txtNama);
    panelForm.add(new JLabel("Stok"));
    panelForm.add(txtStok);
    panelForm.add(new JLabel("Harga"));
    panelForm.add(txtHarga);
    panelForm.add(new JLabel("Kategori"));
    panelForm.add(cmbKategori);
    panelForm.add(new JLabel("Keterangan"));
    panelForm.add(txtKeterangan);

    JButton btnTambah = new JButton("Tambah Barang");
    JButton btnHapus = new JButton("Hapus Barang");
    JButton btnBersihkan = new JButton("Bersihkan");
    JButton btnCari = new JButton("Cari Barang");
    JButton btnEdit = new JButton("Edit Barang");

    JPanel panelTombol = new JPanel(new FlowLayout());
    panelTombol.add(btnTambah);
    panelTombol.add(btnHapus);
    panelTombol.add(btnBersihkan);
    panelTombol.add(btnCari);
    panelTombol.add(btnEdit);

    JPanel panelAtas = new JPanel(new BorderLayout());
    panelAtas.add(panelForm, BorderLayout.CENTER);
    panelAtas.add(panelTombol, BorderLayout.SOUTH);

    String[] kolom = {
        "Kode", "Nama", "Stok", "Harga", "Kategori", "Keterangan"
    };

    modelTabel = new DefaultTableModel(kolom, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tabel = new JTable(modelTabel);

    JScrollPane scrollPane = new JScrollPane(tabel);
    JPanel panelTabel = new JPanel(new BorderLayout());
    panelTabel.setBorder(
            BorderFactory.createTitledBorder("Daftar Inventaris")
    );
    panelTabel.add(scrollPane, BorderLayout.CENTER);

    lblTotalStok = new JLabel("Total Stok: 0");
    lblTotalStok.setFont(new Font("Arial", Font.BOLD, 14));

    JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.LEFT));
    panelBawah.add(lblTotalStok);

    JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
    panelUtama.setBorder(
            BorderFactory.createEmptyBorder(5, 15, 10, 15)
    );

    panelUtama.add(panelAtas, BorderLayout.NORTH);
    panelUtama.add(panelTabel, BorderLayout.CENTER);
    panelUtama.add(panelBawah, BorderLayout.SOUTH);

    add(panelUtama, BorderLayout.CENTER);

    btnTambah.addActionListener(e -> tambahBarang());
    btnHapus.addActionListener(e -> hapusBarang());
    btnBersihkan.addActionListener(e -> bersihkanForm());
    btnCari.addActionListener(e -> cariBarang());
    btnEdit.addActionListener(e -> editBarang());
}

private void cariBarang() {
    String kode = JOptionPane.showInputDialog(
            this,
            "Masukkan kode barang yang dicari:"
    );

    if (kode == null || kode.trim().isEmpty()) {
        return;
    }

    Barang barang = service.cariBarang(kode.trim());

    if (barang != null) {
        for (int i = 0; i < modelTabel.getRowCount(); i++) {
            String kodeTabel =
                    modelTabel.getValueAt(i, 0).toString();

            if (kodeTabel.equalsIgnoreCase(kode.trim())) {
                tabel.setRowSelectionInterval(i, i);
                tabel.scrollRectToVisible(
                        tabel.getCellRect(i, 0, true)
                );
                JOptionPane.showMessageDialog(
                        this, "Barang ditemukan!"
                );
                return;
            }
        }
    } else {
        JOptionPane.showMessageDialog(
                this, "Barang tidak ditemukan!"
        );
    }
}
    private void tambahBarang() {
        try {
            String kode = txtKode.getText().trim();
            String nama = txtNama.getText().trim();
            int stok = Integer.parseInt(txtStok.getText().trim());
            double harga = Double.parseDouble(txtHarga.getText().trim());
            String kategori = (String) cmbKategori.getSelectedItem();
            String keterangan = txtKeterangan.getText().trim();

            if (kode.isEmpty() || nama.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Kode dan nama barang wajib diisi!");
                return;
            }

            if (stok < 0 || harga < 0) {
                JOptionPane.showMessageDialog(this,
                        "Stok dan harga tidak boleh negatif!");
                return;
            }

            if (service.cariBarang(kode) != null) {
                JOptionPane.showMessageDialog(this,
                        "Kode barang sudah digunakan!");
                return;
            }

            Barang barang;

            if (kategori.equals("Elektronik")) {
                int garansi = keterangan.isEmpty()
                        ? 0 : Integer.parseInt(keterangan);

                barang = new BarangElektronik(
                        kode, nama, stok, harga, garansi
                );
            } else {
                barang = new BarangATK(
                        kode, nama, stok, harga, keterangan
                );
            }

            service.tambahBarang(barang);

            modelTabel.addRow(new Object[]{
                kode, nama, stok, harga, kategori, keterangan
            });

            perbaruiTotalStok();
            bersihkanForm();

            JOptionPane.showMessageDialog(this,
                    "Barang berhasil ditambahkan!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Stok, harga, dan garansi harus berupa angka!");
        }
    }

    private void hapusBarang() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih barang yang ingin dihapus!");
            return;
        }

        String kode = modelTabel.getValueAt(baris, 0).toString();

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus barang ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            service.hapusBarang(kode);
            modelTabel.removeRow(baris);
            perbaruiTotalStok();
        }
    }

    private void bersihkanForm() {
        txtKode.setText("");
        txtNama.setText("");
        txtStok.setText("");
        txtHarga.setText("");
        txtKeterangan.setText("");
        cmbKategori.setSelectedIndex(0);
        txtKode.requestFocus();
    }

    private void perbaruiTotalStok() {
        lblTotalStok.setText(
                "Total Stok: " + service.hitungTotalStok()
        );
    }

private void editBarang() {
    int baris = tabel.getSelectedRow();

    if (baris == -1) {
        JOptionPane.showMessageDialog(
                this, "Pilih barang yang ingin diedit!"
        );
        return;
    }

    String kode = modelTabel.getValueAt(baris, 0).toString();
    Barang barang = service.cariBarang(kode);

    if (barang == null) {
        JOptionPane.showMessageDialog(
                this, "Barang tidak ditemukan!"
        );
        return;
    }

    String nama = JOptionPane.showInputDialog(
            this, "Nama Barang:", barang.getNama()
    );

    if (nama == null) return;

    String stokInput = JOptionPane.showInputDialog(
            this, "Stok:", barang.getStok()
    );

    if (stokInput == null) return;

    String hargaInput = JOptionPane.showInputDialog(
            this, "Harga:", barang.getHarga()
    );

    if (hargaInput == null) return;

    try {
        int stok = Integer.parseInt(stokInput);
        double harga = Double.parseDouble(hargaInput);

        if (nama.trim().isEmpty() || stok < 0 || harga < 0) {
            JOptionPane.showMessageDialog(
                    this, "Data tidak valid!"
            );
            return;
        }

        barang.setNama(nama.trim());
        barang.setStok(stok);
        barang.setHarga(harga);

        modelTabel.setValueAt(nama.trim(), baris, 1);
        modelTabel.setValueAt(stok, baris, 2);
        modelTabel.setValueAt(harga, baris, 3);

        perbaruiTotalStok();

        JOptionPane.showMessageDialog(
                this, "Data barang berhasil diperbarui!"
        );

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(
                this, "Stok dan harga harus berupa angka!"
        );
    }
}

}
