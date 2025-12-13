/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import entity.*;
import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.swing.JToggleButton;
/**
 *
 * @author Lenovo
 */
public class ReservasiService {

    private Map<String, Set<String>> jadwalTerpesan = new HashMap<>();

    public ReservasiService() {
        jadwalTerpesan.put("PS5-1", new HashSet<>());
        jadwalTerpesan.put("PS5-2", new HashSet<>());
        jadwalTerpesan.put("XBOX-1", new HashSet<>());
        jadwalTerpesan.put("XBOX-2", new HashSet<>());
        jadwalTerpesan.put("PC", new HashSet<>());

    }


    public void tambahReservasi(String perangkat, String slot) {
        jadwalTerpesan.get(perangkat).add(slot);
    }

    public void cekStatusSlot(
            String perangkatTerpilih,
            Map<String, JToggleButton> slotButtons
    ) {
        resetSlot(slotButtons);

        if (perangkatTerpilih == null) return;

        Set<String> slotTerisi = jadwalTerpesan.get(perangkatTerpilih);

        for (String slot : slotTerisi) {
            JToggleButton btn = slotButtons.get(slot);
            if (btn != null) {
                btn.setEnabled(false);
                btn.setBackground(Color.GRAY);
                btn.setForeground(Color.WHITE);
            }
        }
    }

    public void resetSlot(Map<String, JToggleButton> slotButtons) {
        for (JToggleButton btn : slotButtons.values()) {
            btn.setEnabled(true);
            btn.setBackground(Color.WHITE);
            btn.setForeground(Color.BLACK);
            btn.setSelected(false);
        }
    }
}
  