/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * Akses data tabel nilai
 */
public class crudNilai {
    
    private String username ="root";
    private String password ="";
    private String urlDatabase ="jdbc:mysql://localhost:3306/2410010456_pendidikan";
    public Connection koneksidb;
    public String[] VAR_DATA=null;
    public boolean DUPLIKASIDATA=false;
    
    public crudNilai(){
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
    
    public crudNilai(String username, String password){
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
            String sqlSimpan ="insert into nilai (nis,nama_siswa,kelas,nama_pelajaran,jumlah,nilai,id_admin)"
                    + "value(?,?,?,?,?,?,?)";
            String duplikasi="SELECT*FROM nilai WHERE nis=? AND nama_pelajaran=?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, data[0]);
            cekduplikasi.setString(2, data[3]);
            ResultSet hasil = cekduplikasi.executeQuery();
            if (hasil.next()){
                this.VAR_DATA=new String[]{hasil.getString("nis"), hasil.getString("nama_siswa"), hasil.getString("kelas"), hasil.getString("nama_pelajaran"), hasil.getString("jumlah"), hasil.getString("nilai"), hasil.getString("id_admin")};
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
            String sqlHapus ="delete from nilai where nis=? AND nama_pelajaran=?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kunci[0]);
            perintah.setString(2, kunci[1]);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahData(String[] data){
        try {
            String sqlUbah ="UPDATE nilai SET nama_siswa=?, kelas=?, jumlah=?, nilai=?, id_admin=? WHERE nis=? AND nama_pelajaran=?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(1, data[1]);
            perintah.setString(2, data[2]);
            perintah.setString(3, data[4]);
            perintah.setString(4, data[5]);
            perintah.setString(5, data[6]);
            perintah.setString(6, data[0]);
            perintah.setString(7, data[3]);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

}
