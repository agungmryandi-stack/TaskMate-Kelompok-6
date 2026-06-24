package com.taskmate.dao;

import com.taskmate.model.Jadwal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class JadwalDAO {

    public boolean tambahJadwal(Jadwal jadwal) {
        try {
            Connection conn = KoneksiDB.getConnection();

            String sql = "INSERT INTO jadwal "
                    + "(mata_kuliah, dosen, jam, hari, ruangan) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, jadwal.getMataKuliah());
            ps.setString(2, jadwal.getDosen());
            ps.setString(3, jadwal.getJam());
            ps.setString(4, jadwal.getHari());
            ps.setString(5, jadwal.getRuangan());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error tambah jadwal: " + e.getMessage());
            return false;
        }
    }

    public List<Jadwal> getAll() {
        List<Jadwal> list = new ArrayList<>();

        try {
            Connection conn = KoneksiDB.getConnection();

            String sql = "SELECT * FROM jadwal ORDER BY id DESC";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Jadwal jadwal = new Jadwal();

                jadwal.setId(rs.getInt("id"));
                jadwal.setMataKuliah(rs.getString("mata_kuliah"));
                jadwal.setDosen(rs.getString("dosen"));
                jadwal.setJam(rs.getString("jam"));
                jadwal.setHari(rs.getString("hari"));
                jadwal.setRuangan(rs.getString("ruangan"));

                list.add(jadwal);
            }

        } catch (Exception e) {
            System.out.println("Error tampil jadwal: " + e.getMessage());
        }

        return list;
    }

    public boolean ubahJadwal(Jadwal jadwal) {
        try {
            Connection conn = KoneksiDB.getConnection();

            String sql = "UPDATE jadwal SET "
                    + "mata_kuliah = ?, "
                    + "dosen = ?, "
                    + "jam = ?, "
                    + "hari = ?, "
                    + "ruangan = ? "
                    + "WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, jadwal.getMataKuliah());
            ps.setString(2, jadwal.getDosen());
            ps.setString(3, jadwal.getJam());
            ps.setString(4, jadwal.getHari());
            ps.setString(5, jadwal.getRuangan());
            ps.setInt(6, jadwal.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error ubah jadwal: " + e.getMessage());
            return false;
        }
    }

    public boolean hapusJadwal(int id) {
        try {
            Connection conn = KoneksiDB.getConnection();

            String sql = "DELETE FROM jadwal WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error hapus jadwal: " + e.getMessage());
            return false;
        }
    }
}