/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Lenovo
 */
public class Petugas extends User {

    private String idPetugas;

    public Petugas(String idUser, String nama, String username, String password, String idPetugas) {
        super(idUser, nama, username, password);
        this.idPetugas = idPetugas;
    }

    public String getIdPetugas() { return idPetugas; }
}
