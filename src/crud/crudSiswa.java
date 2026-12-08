/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * Akses data tabel siswa
 */
public class crudSiswa {
    
    private String username ="root";
    private String password ="";
    private String urlDatabase ="jdbc:mysql://localhost:3306/2410010456_pendidikan";
    public Connection koneksidb;
    public String[] VAR_DATA=null;
    public boolean DUPLIKASIDATA=false;
    
    public crudSiswa(){
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.print("database terkoneksi");
        } catch (SQLException e) {
            String msg = (e.getMessage() != null) ? e.getMessage() : e.toString();
            JOptionPane.showMessageDialog(null, msg);
        }
    }
    
    public crudSiswa(String username, String password){
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.print("database terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanData(String[] data){
        try {
            String sqlSimpan ="insert into siswa (nis,nama_siswa,alamat,kelas,jns_kelamin,username,password)"
                    + "value(?,?,?,?,?,?,?)";
            String duplikasi="SELECT*FROM siswa WHERE nis=?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, data[0]);
            ResultSet hasil = cekduplikasi.executeQuery();
            if (hasil.next()){
                this.VAR_DATA=new String[]{hasil.getString("nis"), hasil.getString("nama_siswa"), hasil.getString("alamat"), hasil.getString("kelas"), hasil.getString("jns_kelamin"), hasil.getString("username"), hasil.getString("password")};
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, data[0]);
                perintah.setString(2, data[1]);
                perintah.setString(3, data[2]);
                perintah.setString(4, data[3]);
                perintah.setString(5, data[4]);
                perintah.setString(6, data[5]);
                perintah.setString(7, data[6]);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                this.DUPLIKASIDATA=false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusData(String[] kunci){
        try {
            String sqlHapus ="delete from siswa where nis=?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kunci[0]);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahData(String[] data){
        try {
            String sqlUbah ="UPDATE siswa SET nama_siswa=?, alamat=?, kelas=?, jns_kelamin=?, username=?, password=? WHERE nis=?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(1, data[1]);
            perintah.setString(2, data[2]);
            perintah.setString(3, data[3]);
            perintah.setString(4, data[4]);
            perintah.setString(5, data[5]);
            perintah.setString(6, data[6]);
            perintah.setString(7, data[0]);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

}
