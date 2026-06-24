package com.taskmate.dao;

import com.taskmate.model.Pengeluaran;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PengeluaranDAO {

    // tambah data
    public boolean tambahPengeluaran(Pengeluaran p) {

        try {

            Connection conn = KoneksiDB.getConnection();

            String sql =
                "INSERT INTO pengeluaran "
                + "(nama_pengeluaran, kategori, jumlah, tanggal, keterangan) "
                + "VALUES (?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, p.getNamaPengeluaran());
            ps.setString(2, p.getKategori());
            ps.setDouble(3, p.getJumlah());
            ps.setString(4, p.getTanggal());
            ps.setString(5, p.getKeterangan());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(e.getMessage());
            return false;
        }
    }

    // tampil semua data
    public List<Pengeluaran> getAll() {

        List<Pengeluaran> list =
                new ArrayList<>();

        try {

            Connection conn =
                    KoneksiDB.getConnection();

            String sql =
                    "SELECT * FROM pengeluaran";

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while (rs.next()) {

                Pengeluaran p =
                        new Pengeluaran();

                p.setId(rs.getInt("id"));
                p.setNamaPengeluaran(
                        rs.getString("nama_pengeluaran"));
                p.setKategori(
                        rs.getString("kategori"));
                p.setJumlah(
                        rs.getDouble("jumlah"));
                p.setTanggal(
                        rs.getString("tanggal"));
                p.setKeterangan(
                        rs.getString("keterangan"));

                list.add(p);
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }

        return list;
    }

    // ubah data
    public boolean ubahPengeluaran(Pengeluaran p) {

        try {

            Connection conn =
                    KoneksiDB.getConnection();

            String sql =
                "UPDATE pengeluaran SET "
                + "nama_pengeluaran=?, "
                + "kategori=?, "
                + "jumlah=?, "
                + "tanggal=?, "
                + "keterangan=? "
                + "WHERE id=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, p.getNamaPengeluaran());
            ps.setString(2, p.getKategori());
            ps.setDouble(3, p.getJumlah());
            ps.setString(4, p.getTanggal());
            ps.setString(5, p.getKeterangan());
            ps.setInt(6, p.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(e.getMessage());
            return false;
        }
    }

    // hapus data
    public boolean hapusPengeluaran(int id) {

        try {

            Connection conn =
                    KoneksiDB.getConnection();

            String sql =
                    "DELETE FROM pengeluaran WHERE id=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(e.getMessage());
            return false;
        }
    }
}