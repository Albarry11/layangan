/*
 * Class Main
 * GUI + Multithreading + Polymorphism.
 *
 * Kelompok 4 - IF C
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

    // komponen GUI
    private JTextField tfDiagonal1, tfDiagonal2, tfSisiPendek, tfSisiPanjang, tfTinggi;
    private JComboBox<String> cbJenisBangun;
    private JButton btnHitung, btnGenerate, btnStart, btnInterrupt, btnReset;
    private JTextField tfJumlahData, tfJumlahThread;
    private JTextArea taLog;
    private JTable table;
    private DefaultTableModel tableModel;

    // data dan thread
    private BangunDatar[] data;
    private Thread[] threads;

    // inner class ProsesThread - extends Thread
    private class ProsesThread extends Thread {
        private int idxThread;
        private int totalThread;

        public ProsesThread(int idxThread, int totalThread) {
            this.idxThread = idxThread;
            this.totalThread = totalThread;
        }

        @Override
        public void run() {
            try {
                for (int i = idxThread; i < data.length; i += totalThread) {
                    // cek interrupt
                    if (Thread.interrupted()) {
                        final int id = idxThread;
                        SwingUtilities.invokeLater(() ->
                            taLog.append("[Thread-" + id + "] DI-INTERRUPT! Berhenti.\n"));
                        return;
                    }

                    final int index = i;
                    final int id = idxThread;

                    // synchronized biar tabel ga crash
                    synchronized (tableModel) {
                        SwingUtilities.invokeLater(() -> {
                            tableModel.addRow(data[index].toRow(index + 1));
                        });
                    }

                    // log tiap 10000 data
                    if (i % 10000 == 0) {
                        SwingUtilities.invokeLater(() ->
                            taLog.append("[Thread-" + id + "] Memproses data ke-" + index + "...\n"));
                    }

                    // sleep biar bisa di-interrupt
                    if (i % 1000 == 0) {
                        Thread.sleep(1);
                    }
                }

                // thread selesai, interrupt thread lain
                final int id = idxThread;
                SwingUtilities.invokeLater(() ->
                    taLog.append("[Thread-" + id + "] SELESAI! Meng-interrupt thread lain.\n"));

                for (Thread t : threads) {
                    if (t != null && t != Thread.currentThread() && t.isAlive()) {
                        t.interrupt();
                    }
                }

            } catch (InterruptedException e) {
                final int id = idxThread;
                SwingUtilities.invokeLater(() ->
                    taLog.append("[Thread-" + id + "] Terkena InterruptedException!\n"));
            }
        }
    }

    // constructor - bangun GUI
    public Main() {
        super("Geometri Layang-Layang - Kelompok 4, IF C");
        setSize(1100, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // panel cover (NORTH)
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

        // panel input (WEST)
        JPanel panelInput = new JPanel();
        panelInput.setLayout(new BoxLayout(panelInput, BoxLayout.Y_AXIS));
        panelInput.setPreferredSize(new Dimension(280, 0));
        panelInput.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 0));

        // section input manual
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
        tfTinggi.setEnabled(false); // default disabled karena 2D
        panelManual.add(tfTinggi);

        panelManual.add(new JLabel(""));
        btnHitung = new JButton("Hitung");
        panelManual.add(btnHitung);

        panelInput.add(panelManual);

        // section multithreading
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

        // panel output (CENTER)
        JPanel panelOutput = new JPanel(new BorderLayout(5, 5));
        panelOutput.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 5));

        // tabel hasil
        String[] kolom = {"No", "Jenis", "D1", "D2", "Sisi Pendek", "Sisi Panjang",
                          "Luas", "Keliling", "Volume", "Luas Permukaan"};
        tableModel = new DefaultTableModel(kolom, 0);
        table = new JTable(tableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollTable = new JScrollPane(table);
        scrollTable.setBorder(BorderFactory.createTitledBorder("Hasil Perhitungan"));
        panelOutput.add(scrollTable, BorderLayout.CENTER);

        // log
        taLog = new JTextArea(10, 40);
        taLog.setEditable(false);
        taLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollLog = new JScrollPane(taLog);
        scrollLog.setBorder(BorderFactory.createTitledBorder("Log Thread"));
        scrollLog.setPreferredSize(new Dimension(0, 180));
        panelOutput.add(scrollLog, BorderLayout.SOUTH);

        add(panelOutput, BorderLayout.CENTER);

        // event handler
        btnHitung.addActionListener(e -> hitungManual());
        btnGenerate.addActionListener(e -> generateData());
        btnStart.addActionListener(e -> startThreads());
        btnInterrupt.addActionListener(e -> interruptAllThreads());
        btnReset.addActionListener(e -> resetAll());

        // enable/disable field tinggi sesuai jenis bangun
        cbJenisBangun.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String jenis = (String) cbJenisBangun.getSelectedItem();
                boolean is3D = !jenis.equals("Layang-Layang");
                tfTinggi.setEnabled(is3D);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // hitung dari input manual user (polymorphism)
    private void hitungManual() {
        try {
            double d1 = Double.parseDouble(tfDiagonal1.getText());
            double d2 = Double.parseDouble(tfDiagonal2.getText());
            double sp = Double.parseDouble(tfSisiPendek.getText());
            double lp = Double.parseDouble(tfSisiPanjang.getText());

            String jenis = (String) cbJenisBangun.getSelectedItem();

            // polymorphism: satu variabel superclass, bisa diisi child manapun
            BangunDatar obj;

            if (jenis.equals("Layang-Layang")) {
                obj = new LayangLayang(d1, d2, sp, lp);
            } else if (jenis.equals("Limas Layang-Layang")) {
                double tinggi = Double.parseDouble(tfTinggi.getText());
                obj = new LimasLayangLayang(d1, d2, sp, lp, tinggi);
            } else {
                double tinggi = Double.parseDouble(tfTinggi.getText());
                obj = new PrismaLayangLayang(d1, d2, sp, lp, tinggi);
            }

            taLog.append("[Manual] Jenis: " + obj.getJenis()
                       + " | Luas: " + String.format("%.2f", obj.getLuas())
                       + " | Keliling: " + String.format("%.2f", obj.getKeliling()) + "\n");

            tableModel.addRow(obj.toRow(tableModel.getRowCount() + 1));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Masukkan angka yang valid pada semua field!",
                "Error Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    // generate data random > 99000
    private void generateData() {
        int jumlahData;
        try {
            jumlahData = Integer.parseInt(tfJumlahData.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Masukkan jumlah data yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        data = new BangunDatar[jumlahData];

        for (int i = 0; i < jumlahData; i++) {
            // random > 99000
            double d1 = 99001 + Math.random() * 100000;
            double d2 = 99001 + Math.random() * 100000;
            double sp = 99001 + Math.random() * 100000;
            double lp = 99001 + Math.random() * 100000;
            double tLimas = 99001 + Math.random() * 100000;
            double tPrisma = 99001 + Math.random() * 100000;

            // polymorphism: array superclass diisi 3 jenis child bergantian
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

    // start multithreading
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

        tableModel.setRowCount(0);
        taLog.append("[System] Mulai multithreading dengan " + jumlahThread + " thread...\n");

        threads = new Thread[jumlahThread];
        for (int t = 0; t < jumlahThread; t++) {
            threads[t] = new ProsesThread(t, jumlahThread);
            threads[t].start();
            taLog.append("[System] Thread-" + t + " dimulai (start).\n");
        }
    }

    // interrupt semua thread
    private void interruptAllThreads() {
        if (threads != null) {
            for (Thread t : threads) {
                if (t != null && t.isAlive()) {
                    t.interrupt();
                }
            }
            taLog.append("[System] Semua thread telah di-INTERRUPT oleh user!\n");
        } else {
            taLog.append("[System] Tidak ada thread yang sedang berjalan.\n");
        }
    }

    // reset semua
    private void resetAll() {
        taLog.setText("");
        tableModel.setRowCount(0);
        data = null;
        threads = null;
        taLog.append("[System] Reset berhasil. Semua data dihapus.\n");
    }

    // entry point
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}