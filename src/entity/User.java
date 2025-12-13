/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Lenovo
 */
public class User {
    protected String idUser;
    protected String nama;
    protected String username;
    protected String password;

    public User(String idUser, String nama, String username, String password) {
        this.idUser = idUser;
        this.nama = nama;
        this.username = username;
        this.password = password;
    }

    public String getIdUser() { return idUser; }
    public String getNama() { return nama; }
    public String getUsername() { return username; }

    public void setNama(String nama) { this.nama = nama; }
    public void setPassword(String password) { this.password = password; }
}

