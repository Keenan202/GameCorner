/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import entity.*;
/**
 *
 * @author Lenovo
 */
public class LaporanService {

    public Laporan generateLaporan(String periode) {
        return new Laporan(periode, "Isi laporan peminjaman");
    }
}

