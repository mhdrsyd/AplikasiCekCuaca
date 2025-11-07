/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ApkCuaca;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.StringTokenizer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author rasyi
 */
public class DataManager {

    public static void simpanKeCSV(DefaultTableModel model, String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (int i = 0; i < model.getRowCount(); i++) {
                for (int j = 0; j < model.getColumnCount(); j++) {
                    writer.append(model.getValueAt(i, j).toString());
                    if (j < model.getColumnCount() - 1) writer.append(",");
                }
                writer.append("\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static DefaultTableModel muatDariCSV(String fileName) {
        DefaultTableModel model = new DefaultTableModel(new String[]{"Kota", "Kondisi", "Suhu (°C)"}, 0);
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                StringTokenizer st = new StringTokenizer(line, ",");
                String kota = st.nextToken();
                String kondisi = st.nextToken();
                String suhu = st.nextToken();
                model.addRow(new Object[]{kota, kondisi, suhu});
            }
            return model;
        } catch (Exception e) {
            System.out.println("Gagal memuat CSV: " + e.getMessage());
            return null;
        }
    }
}
