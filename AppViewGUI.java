import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AppViewGUI {

    // ==============================
    // DEKLARASI GLOBAL MVC
    // ==============================
    private HeroDAO heroDAO = new HeroDAO();

    // Komponen Input
    private JTextField txtNama = new JTextField(15);
    private JTextField txtLevel = new JTextField(15);

    private JButton btnSimpan = new JButton("Simpan ke DB");
    private JButton btnHapus = new JButton("Hapus Data");

    // JTable
    private DefaultTableModel tableModel;
    private JTable tableHero;


    // ==============================
    // Main Method
    // ==============================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AppViewGUI().buildUI());
    }


    // ==============================
    // Membangun Tampilan GUI
    // ==============================
    public void buildUI() {

        JFrame frame = new JFrame("Database Guild Manager");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);


        // ==============================
        // Panel Input
        // ==============================
        JPanel panelInput = new JPanel(new GridLayout(4, 2, 5, 5));

        panelInput.add(new JLabel("Nama Hero :"));
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Level :"));
        panelInput.add(txtLevel);

        panelInput.add(new JLabel(""));
        panelInput.add(btnSimpan);

        panelInput.add(new JLabel(""));
        panelInput.add(btnHapus);



        // ==============================
        // JTable
        // ==============================
        String[] kolom = {
                "ID",
                "Nama Hero",
                "Level"
        };

        tableModel = new DefaultTableModel(kolom, 0);

        tableHero = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tableHero);



        // ==============================
        // Tambahkan ke Frame
        // ==============================
        frame.add(panelInput, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);



        // Event dan Load Data
        initListeners();
        loadDataTabel();


        frame.setVisible(true);
    }



    // ==============================
    // Event Tombol
    // ==============================
    private void initListeners() {


        // ==============================
        // SIMPAN DATA
        // ==============================
        btnSimpan.addActionListener(e -> {

            try {

                String nama = txtNama.getText();

                int level = Integer.parseInt(txtLevel.getText());


                Hero hero = new Hero(nama, level);


                heroDAO.simpanPahlawan(hero);


                JOptionPane.showMessageDialog(
                        null,
                        "Data berhasil disimpan!"
                );


                txtNama.setText("");
                txtLevel.setText("");


                loadDataTabel();


            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Level harus berupa angka!"
                );

            }

        });



        // ==============================
        // HAPUS DATA INTERAKTIF
        // ==============================
        btnHapus.addActionListener(e -> {


            // Mengambil baris yang dipilih user
            int barisDipilih = tableHero.getSelectedRow();



            // Jika belum memilih baris
            if (barisDipilih == -1) {


                JOptionPane.showMessageDialog(
                        null,
                        "Pilih baris yang mau dihapus dulu!"
                );


            } else {


                // Ambil ID dari kolom pertama JTable
                int idTarget = (int) tableHero.getValueAt(
                        barisDipilih,
                        0
                );



                // Kirim ID ke DAO
                heroDAO.hapusHero(idTarget);



                // Refresh JTable
                loadDataTabel();



                JOptionPane.showMessageDialog(
                        null,
                        "Data berhasil dihapus dari Database!"
                );

            }


        });

    }




    // ==============================
    // Load Data ke JTable
    // ==============================
    private void loadDataTabel() {


        // Bersihkan tabel lama
        tableModel.setRowCount(0);



        // Ambil data dari database
        List<Hero> daftarHero = heroDAO.ambilSemuaHero();



        // Masukkan data ke JTable
        for (Hero h : daftarHero) {


            tableModel.addRow(new Object[]{

                    h.getId(),
                    h.getNama(),
                    h.getLevel()

            });

        }

    }

}