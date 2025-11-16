package Models;

import DataBase.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HouseDAO {
    private Connection conn;

    public HouseDAO (){
        conn = DBConnection.getConnection();
    }

    //Create
    public void create(House house) throws SQLException{
        String sql = "INSERT INTO house (name, founder) VALUES (?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, house.getName());
        ps.setString(2, house.getFounder());
        ps.executeUpdate();
        ps.close();
    }

    //Read
    public List<House>getAll() throws SQLException{
        List<House> list = new ArrayList<>();
        String sql = "SELECT * FROM house";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()){
            list.add(
                    new House(
                            rs.getString("name"),
                            rs.getString("founder")
            ));
        }
        rs.close();
        return list;
    }

    //Update


    //Delete
    public void delete (int id) throws SQLException {
        String sql = "delete from house where id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }


}
