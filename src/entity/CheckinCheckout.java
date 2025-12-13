/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Lenovo
 */
public class CheckinCheckout {
    private Pemesanan pemesanan;
    private String waktuCheckin;
    private String waktuCheckout;

    public CheckinCheckout(Pemesanan pemesanan) {
        this.pemesanan = pemesanan;
    }

    public void setCheckin(String waktu) { this.waktuCheckin = waktu; }
    public void setCheckout(String waktu) { this.waktuCheckout = waktu; }
}
