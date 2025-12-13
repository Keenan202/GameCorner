/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Lenovo
 */
public class Mahasiswa extends User {

    private String nim;

    public Mahasiswa(String idUser, String nama, String username, String password, String nim) {
        super(idUser, nama, username, password);
        this.nim = nim;
    }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
}
