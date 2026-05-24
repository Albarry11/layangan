/*
 * Class Main
 * Main class — GUI + Multithreading + Polymorphism.
 * Semua class dipanggil di main class ini.
 * 
 * GUI: Menggunakan Swing (JFrame, JPanel, JTable, JTextArea, JButton, JComboBox, dll)
 *      Layout: BorderLayout (utama), GridLayout (panel input)
 * 
 * POLYMORPHISM: BangunDatar obj = new LayangLayang(...) / new LimasLayangLayang(...) / new PrismaLayangLayang(...)
 *   Satu method getJenis() — 3 hasil berbeda tergantung subclass!
 * 
 * MULTITHREADING: Inner class ProsesThread extends Thread
 *   - Thread.run(), Thread.start(), Thread.interrupt()
 *   - Thread saling menginterrupt setelah selesai
 *   - synchronized untuk sinkronisasi akses tabel
 *   - SwingUtilities.invokeLater() untuk thread-safe GUI update
 *   - Data > 99.000 menggunakan Math.random()
 * 
 * INPUT: Ada input manual dari user (diagonal1, diagonal2, sisiPendek, sisiPanjang, tinggi)
 * 
 * Pemilik class: Kelompok 4 — IF C
 *   Azarya Shalom Widura    / 123240232
 *   Albarry Hirzi Iskandar  / 123220209
 *   Muhammad Faiz            / 123240009
 *   Muhammad Wingga Tribaya  / 123240008
 */
package bangunlayang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {

    // === ENCAPSULATION: Komponen GUI private ===
    private JTextField tfDiagonal1, tfDiagonal2, tfSisiPendek, tfSisiPanjang, tfTinggi;
    private JComboBox<String> cbJenisBangun;
    private JButton btnHitung, btnGenerate, btnStart, btnInterrupt, btnReset;
    private JTextField tfJumlahData, tfJumlahThread;
    private JTextArea taLog;
    private JTable table;
    private DefaultTableModel tableModel;

    // === Atribut Data dan Thread ===
    private BangunDatar[] data;   // POLYMORPHISM: array bertipe superclass
    private Thread[] threads;     // Array thread untuk multithreading

    // ====================================================================
    // INNER CLASS: ProsesThread extends Thread
    // Sesuai PPT "Multithreading" slide 4: extends Thread
    // Inner class akan menghasilkan file Main$ProsesThread.class saat compile
    // ====================================================================

    /**
     * Inner class ProsesThread — Thread untuk memproses data secara paralel.
     * Extends Thread (bukan implements Runnable) sesuai PPT dosen.
     * Thread bisa saling meng-interrupt setelah selesai.
     */
    private class ProsesThread extends Thread {
        private int idxThread;
        private int totalThread;

        /** Constructor: menerima index thread dan total jumlah thread */
        public ProsesThread(int idxThread, int totalThread) {
            this.idxThread = idxThread;
            this.totalThread = totalThread;
        }

        /**
         * Method run() — badan thread yang dieksekusi saat thread.start().
         * Memproses data dengan pembagian index (striding).
         * Mengecek interrupt status agar bisa dihentikan oleh thread lain.
         */
        @Override
        public void run() {
            try {
                for (int i = idxThread; i < data.length; i += totalThread) {
                    // Cek apakah thread sudah di-interrupt oleh thread lain atau user
                    if (Thread.interrupted()) {
                        final int id = idxThread;
                        SwingUtilities.invokeLater(() ->
                            taLog.append("[Thread-" + id + "] DI-INTERRUPT! Berhenti.\n"));
                        return;
                    }

                    final int index = i;
                    final int id = idxThread;

                    // synchronized: sinkronisasi agar tabel tidak crash
                    // saat diakses oleh banyak thread bersamaan
                    synchronized (tableModel) {
                        SwingUtilities.invokeLater(() -> {
                            tableModel.addRow(data[index].toRow(index + 1));
                        });
                    }

                    // Log setiap 10000 data agar tidak terlalu banyak output
                    if (i % 10000 == 0) {
                        SwingUtilities.invokeLater(() ->
                            taLog.append("[Thread-" + id + "] Memproses data ke-" + index + "...\n"));
                    }

                    // Thread.sleep agar thread bisa di-interrupt (setiap 1000 iterasi)
                    // Tanpa sleep, InterruptedException tidak bisa ditangkap
                    if (i % 1000 == 0) {
                        Thread.sleep(1);
                    }
                }

                // ============================================================
                // SALING INTERRUPT: Thread yang selesai meng-interrupt thread lain
                // Sesuai catatan evaluasi: "thread bisa saling menginterrupt"
                // ============================================================
                final int id = idxThread;
                SwingUtilities.invokeLater(() ->
                    taLog.append("[Thread-" + id + "] SELESAI! Meng-interrupt thread lain.\n"));

                for (Thread t : threads) {
                    if (t != null && t != Thread.currentThread() && t.isAlive()) {
                        t.interrupt(); // interrupt thread lain yang masih berjalan
                    }
                }

            } catch (InterruptedException e) {
                // Thread ditangkap InterruptedException dari Thread.sleep()
                final int id = idxThread;
                SwingUtilities.invokeLater(() ->
                    taLog.append("[Thread-" + id + "] Terkena InterruptedException!\n"));
            }
        }
    }

    // ====================================================================
    // CONSTRUCTOR: Membangun GUI
    // ====================================================================

    /**
     * Constructor Main — membangun seluruh antarmuka GUI.
     * Menggunakan BorderLayout sebagai layout utama.
     */
    public Main() {
        super("Geometri Layang-Layang — Kelompok 4, IF C");
        setSize(1100, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // ==================== NORTH: Cover Panel ====================
        JPanel panelCover = new JPanel(new GridLayout(3, 1));
        panelCover.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(5, 5, 0, 5),
            BorderFactory.createTitledBorder("Cover")));

        JLabel lblJudul = new JLabel("GEOMETRI LAYANG-LAYANG", JLabel.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelCover.add(lblJudul);

        panelCover.add(new JLabel(
            "Kelas: IF C  |  Kelompok 4  |  Mata Kuliah: Pemrograman Berorientasi Objek",
            JLabel.CENTER));

        panelCover.add(new JLabel(
            "Azarya (123240232) | Albarry (123220209) | Faiz (123240009) | Wingga (123240008)",
            JLabel.CENTER));

        add(panelCover, BorderLayout.NORTH);

        // ==================== WEST: Input Panel ====================
        JPanel panelInput = new JPanel();
        panelInput.setLayout(new BoxLayout(panelInput, BoxLayout.Y_AXIS));
        panelInput.setPreferredSize(new Dimension(280, 0));
        panelInput.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 0));

        // --- Section 1: Input Manual ---
        JPanel panelManual = new JPanel(new GridLayout(0, 2, 5, 4));
        panelManual.setBorder(BorderFactory.createTitledBorder("Input Manual"));

        panelManual.add(new JLabel(" Jenis Bangun:"));
        cbJenisBangun = new JComboBox<>(new String[]{
            "Layang-Layang", "Limas Layang-Layang", "Prisma Layang-Layang"});
        panelManual.add(cbJenisBangun);

        panelManual.add(new JLabel(" Diagonal 1:"));
        tfDiagonal1 = new JTextField("10");
        panelManual.add(tfDiagonal1);

        panelManual.add(new JLabel(" Diagonal 2:"));
        tfDiagonal2 = new JTextField("8");
        panelManual.add(tfDiagonal2);

        panelManual.add(new JLabel(" Sisi Pendek:"));
        tfSisiPendek = new JTextField("5");
        panelManual.add(tfSisiPendek);

        panelManual.add(new JLabel(" Sisi Panjang:"));
        tfSisiPanjang = new JTextField("7");
        panelManual.add(tfSisiPanjang);

        panelManual.add(new JLabel(" Tinggi (3D):"));
        tfTinggi = new JTextField("12");
        tfTinggi.setEnabled(false); // Default disabled karena default = 2D
        panelManual.add(tfTinggi);

        panelManual.add(new JLabel("")); // Spacer
        btnHitung = new JButton("Hitung");
        panelManual.add(btnHitung);

        panelInput.add(panelManual);

        // --- Section 2: Multithreading ---
        JPanel panelThread = new JPanel(new GridLayout(0, 2, 5, 4));
        panelThread.setBorder(BorderFactory.createTitledBorder("Multithreading"));

        panelThread.add(new JLabel(" Jumlah Data:"));
        tfJumlahData = new JTextField("100000");
        panelThread.add(tfJumlahData);

        panelThread.add(new JLabel(" Jumlah Thread:"));
        tfJumlahThread = new JTextField("5");
        panelThread.add(tfJumlahThread);

        btnGenerate = new JButton("Generate Data");
        panelThread.add(btnGenerate);
        btnStart = new JButton("Start Thread");
        panelThread.add(btnStart);

        btnInterrupt = new JButton("Interrupt Thread");
        panelThread.add(btnInterrupt);
        btnReset = new JButton("Reset");
        panelThread.add(btnReset);

        panelInput.add(panelThread);

        add(panelInput, BorderLayout.WEST);

        // ==================== CENTER: Output Panel ====================
        JPanel panelOutput = new JPanel(new BorderLayout(5, 5));
        panelOutput.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 5));

        // Tabel hasil perhitungan
        String[] kolom = {"No", "Jenis", "D1", "D2", "Sisi Pendek", "Sisi Panjang",
                          "Luas", "Keliling", "Volume", "Luas Permukaan"};
        tableModel = new DefaultTableModel(kolom, 0);
        table = new JTable(tableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollTable = new JScrollPane(table);
        scrollTable.setBorder(BorderFactory.createTitledBorder("Hasil Perhitungan"));
        panelOutput.add(scrollTable, BorderLayout.CENTER);

        // Log thread
        taLog = new JTextArea(10, 40);
        taLog.setEditable(false);
        taLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollLog = new JScrollPane(taLog);
        scrollLog.setBorder(BorderFactory.createTitledBorder("Log Thread"));
        scrollLog.setPreferredSize(new Dimension(0, 180));
        panelOutput.add(scrollLog, BorderLayout.SOUTH);

        add(panelOutput, BorderLayout.CENTER);

        // ==================== Event Handler (Lambda) ====================
        btnHitung.addActionListener(e -> hitungManual());
        btnGenerate.addActionListener(e -> generateData());
        btnStart.addActionListener(e -> startThreads());
        btnInterrupt.addActionListener(e -> interruptAllThreads());
        btnReset.addActionListener(e -> resetAll());

        // Enable/disable field Tinggi berdasarkan jenis bangun yang dipilih
        cbJenisBangun.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String jenis = (String) cbJenisBangun.getSelectedItem();
                boolean is3D = !jenis.equals("Layang-Layang");
                tfTinggi.setEnabled(is3D);
            }
        });

        // Tampilkan window
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ====================================================================
    // METHOD: Input Manual — Hitung 1 data dari input user
    // ====================================================================

    /**
     * Method hitungManual: menghitung dari input manual user.
     * POLYMORPHISM terlihat di sini:
     *   BangunDatar obj = new LayangLayang(...) / new LimasLayangLayang(...) / new PrismaLayangLayang(...)
     *   Satu variabel bertipe superclass, bisa menampung berbagai subclass.
     */
    private void hitungManual() {
        try {
            // Ambil input dari user
            double d1 = Double.parseDouble(tfDiagonal1.getText());
            double d2 = Double.parseDouble(tfDiagonal2.getText());
            double sp = Double.parseDouble(tfSisiPendek.getText());
            double lp = Double.parseDouble(tfSisiPanjang.getText());

            String jenis = (String) cbJenisBangun.getSelectedItem();

            // ============================================================
            // POLYMORPHISM: satu variabel superclass, banyak bentuk subclass
            // ============================================================
            BangunDatar obj; // tipe superclass

            if (jenis.equals("Layang-Layang")) {
                obj = new LayangLayang(d1, d2, sp, lp);
            } else if (jenis.equals("Limas Layang-Layang")) {
                double tinggi = Double.parseDouble(tfTinggi.getText());
                obj = new LimasLayangLayang(d1, d2, sp, lp, tinggi);
            } else {
                double tinggi = Double.parseDouble(tfTinggi.getText());
                obj = new PrismaLayangLayang(d1, d2, sp, lp, tinggi);
            }

            // Satu method getJenis() — hasil berbeda tergantung subclass!
            taLog.append("[Manual] Jenis: " + obj.getJenis()
                       + " | Luas: " + String.format("%.2f", obj.getLuas())
                       + " | Keliling: " + String.format("%.2f", obj.getKeliling()) + "\n");

            // Tambahkan ke tabel
            tableModel.addRow(obj.toRow(tableModel.getRowCount() + 1));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Masukkan angka yang valid pada semua field!",
                "Error Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ====================================================================
    // METHOD: Generate Data (Math.random() > 99000)
    // ====================================================================

    /**
     * Method generateData: membuat data secara otomatis menggunakan Math.random().
     * Nilai setiap atribut > 99.000 (sesuai ketentuan evaluasi).
     * POLYMORPHISM: array BangunDatar[] menampung 3 jenis subclass berbeda.
     */
    private void generateData() {
        int jumlahData;
        try {
            jumlahData = Integer.parseInt(tfJumlahData.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Masukkan jumlah data yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // POLYMORPHISM: array bertipe superclass BangunDatar
        data = new BangunDatar[jumlahData];

        for (int i = 0; i < jumlahData; i++) {
            // Math.random() menghasilkan bilangan acak > 99.000
            // Sesuai ketentuan: "harus lebih besar dari 99.000 dengan cara Math."
            double d1 = 99001 + Math.random() * 100000;
            double d2 = 99001 + Math.random() * 100000;
            double sp = 99001 + Math.random() * 100000;
            double lp = 99001 + Math.random() * 100000;
            double tLimas = 99001 + Math.random() * 100000;
            double tPrisma = 99001 + Math.random() * 100000;

            // POLYMORPHISM: satu superclass (BangunDatar), 3 bentuk subclass
            if (i % 3 == 0) {
                data[i] = new LayangLayang(d1, d2, sp, lp);
            } else if (i % 3 == 1) {
                data[i] = new LimasLayangLayang(d1, d2, sp, lp, tLimas);
            } else {
                data[i] = new PrismaLayangLayang(d1, d2, sp, lp, tPrisma);
            }
        }

        taLog.append("[System] Data berhasil di-generate: " + jumlahData
                   + " objek (nilai > 99.000 menggunakan Math.random())\n");
    }

    // ====================================================================
    // METHOD: Start Multithreading
    // ====================================================================

    /**
     * Method startThreads: memulai pemrosesan data menggunakan banyak thread.
     * Menggunakan inner class ProsesThread extends Thread.
     * Thread saling menginterrupt setelah salah satu selesai.
     */
    private void startThreads() {
        if (data == null) {
            JOptionPane.showMessageDialog(this,
                "Generate data terlebih dahulu!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int jumlahThread;
        try {
            jumlahThread = Integer.parseInt(tfJumlahThread.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Masukkan jumlah thread yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Reset tabel
        tableModel.setRowCount(0);
        taLog.append("[System] Mulai multithreading dengan " + jumlahThread + " thread...\n");

        // Buat dan jalankan thread-thread
        threads = new Thread[jumlahThread];
        for (int t = 0; t < jumlahThread; t++) {
            threads[t] = new ProsesThread(t, jumlahThread);
            threads[t].start(); // start() memanggil run() secara otomatis
            taLog.append("[System] Thread-" + t + " dimulai (start).\n");
        }
    }

    // ====================================================================
    // METHOD: Interrupt semua Thread (User manual interrupt)
    // ====================================================================

    /**
     * Method interruptAllThreads: user meng-interrupt semua thread yang sedang berjalan.
     * Menunjukkan bahwa thread bisa di-interrupt dari luar (oleh user atau thread lain).
     */
    private void interruptAllThreads() {
        if (threads != null) {
            for (Thread t : threads) {
                if (t != null && t.isAlive()) {
                    t.interrupt(); // kirim sinyal interrupt ke thread
                }
            }
            taLog.append("[System] Semua thread telah di-INTERRUPT oleh user!\n");
        } else {
            taLog.append("[System] Tidak ada thread yang sedang berjalan.\n");
        }
    }

    // ====================================================================
    // METHOD: Reset semua data dan tampilan
    // ====================================================================

    /** Method resetAll: menghapus semua data, tabel, dan log */
    private void resetAll() {
        taLog.setText("");
        tableModel.setRowCount(0);
        data = null;
        threads = null;
        taLog.append("[System] Reset berhasil. Semua data dihapus.\n");
    }

    // ====================================================================
    // METHOD MAIN: Entry point program
    // ====================================================================

    /**
     * Method main: semua class dipanggil di sini.
     * Menunjukkan bahwa semua class (LayangLayang, LimasLayangLayang,
     * PrismaLayangLayang) dipakai melalui GUI dan Polymorphism.
     */
    public static void main(String[] args) {
        // Jalankan GUI di Event Dispatch Thread (best practice Swing)
        SwingUtilities.invokeLater(() -> new Main());
    }
}