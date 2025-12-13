/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Lenovo
 */
public class Perangkat {
    private String idPerangkat;
    private String jenis;
    private boolean tersedia;

    public Perangkat(String idPerangkat, String jenis, boolean tersedia) {
        this.idPerangkat = idPerangkat;
        this.jenis = jenis;
        this.tersedia = tersedia;
    }

    public String getIdPerangkat() { return idPerangkat; }
    public String getJenis() { return jenis; }
    public boolean isTersedia() { return tersedia; }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}

