package com.taskmate.dao;

import com.taskmate.model.Tugas;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TugasDAO {

    // tambah data
    public boolean tambahTugas(Tugas tugas) {
        try {
            Connection conn = KoneksiDB.getConnection();

            String sql =
                "INSERT INTO tugas "
                + "(nama_tugas, mata_kuliah, deadline, prioritas, status_tugas) "
                + "VALUES (?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, tugas.getNamaTugas());
            ps.setString(2, tugas.getMataKuliah());
            ps.setString(3, tugas.getDeadline());
            ps.setString(4, tugas.getPrioritas());
            ps.setString(5, tugas.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // ambil semua data
    public List<Tugas> getAll() {
        List<Tugas> list = new ArrayList<>();

        try {
            Connection conn = KoneksiDB.getConnection();

            String sql = "SELECT * FROM tugas";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Tugas tugas = new Tugas();

                tugas.setId(rs.getInt("id"));
                tugas.setNamaTugas(rs.getString("nama_tugas"));
                tugas.setMataKuliah(rs.getString("mata_kuliah"));
                tugas.setDeadline(rs.getString("deadline"));
                tugas.setPrioritas(rs.getString("prioritas"));
                tugas.setStatus(rs.getString("status_tugas"));

                list.add(tugas);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return list;
    }
    public boolean ubahTugas(Tugas tugas) {

    try {

        Connection conn = KoneksiDB.getConnection();

        String sql =
            "UPDATE tugas SET "
            + "nama_tugas=?, "
            + "mata_kuliah=?, "
            + "deadline=?, "
            + "prioritas=?, "
            + "status_tugas=? "
            + "WHERE id=?";

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setString(1, tugas.getNamaTugas());
        ps.setString(2, tugas.getMataKuliah());
        ps.setString(3, tugas.getDeadline());
        ps.setString(4, tugas.getPrioritas());
        ps.setString(5, tugas.getStatus());
        ps.setInt(6, tugas.getId());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {

        System.out.println(e.getMessage());
        return false;
    }
}
    public boolean hapusTugas(int id) {

    try {

        Connection conn =
                KoneksiDB.getConnection();

        String sql =
                "DELETE FROM tugas WHERE id=?";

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