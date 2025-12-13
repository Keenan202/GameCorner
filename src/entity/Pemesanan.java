/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Lenovo
 */
public class Pemesanan {
    private String idPemesanan;
    private Mahasiswa mahasiswa;
    private Perangkat perangkat;
    private SlotWaktu slotWaktu;
    private String status;

    public Pemesanan(String idPemesanan, Mahasiswa mahasiswa,
                     Perangkat perangkat, SlotWaktu slotWaktu, String status) {
        this.idPemesanan = idPemesanan;
        this.mahasiswa = mahasiswa;
        this.perangkat = perangkat;
        this.slotWaktu = slotWaktu;
        this.status = status;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

