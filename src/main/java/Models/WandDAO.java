package Models;

import DataBase.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WandDAO {
    private Connection conn;

    public WandDAO(){
        conn = DBConnection.getConnection();
    }

    //create
    public void create(Wand wand) throws SQLException {
        String sql = "INSERT INTO wand (wood, core, length) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, wand.getWood());
        ps.setString(2, wand.getCore());
        ps.setDouble(3, wand.getLength());
        ps.executeUpdate();
        ps.close();
    }

    //read
    public List<Wand> getAll() throws SQLException{
        List<Wand> list = new ArrayList<>();
        try{
            String sql = "SELECT * FROM wand";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()){
                Wand w = new Wand();
                w.setWood(rs.getString("wood"));
                w.setCore(rs.getString("core"));
                w.setLength(rs.getDouble("length"));
                list.add(w);
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("❌ERROR❌" + e.getMessage());
        }
        return list;
    }

    //Delete
    public void delete (int id) throws SQLException {
        String sql = "delete from wand where id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }
}
