/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Lenovo
 */
public class SlotWaktu {
    private String jamMulai;
    private String jamSelesai;

    public SlotWaktu(String jamMulai, String jamSelesai) {
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    public String getJamMulai() { return jamMulai; }
    public String getJamSelesai() { return jamSelesai; }
}

