package TruckMgt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.Statement;

public class TruckService {
    public void addTruck(Truck truck) {
        String sql = "insert into truck (name, model, capacity, driver_name) values (?, ?, ?, ?)";
        try {
            Connection connection = ConnectionDetails.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, truck.getName());
            preparedStatement.setString(2, truck.getModel());
            preparedStatement.setInt(3, truck.getCapacity());
            preparedStatement.setString(4, truck.getDriverName());
            int updated = preparedStatement.executeUpdate();
            System.out.println("Rows Updated: " +updated);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Truck getTruckById(int id) {
        String sql = "select * from truck where id = ?";
        Truck truck = new Truck();
        try {
            Connection connection = ConnectionDetails.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()) {
                truck.setId(resultSet.getInt(1));
                truck.setName(resultSet.getString(2));
                truck.setModel(resultSet.getString(3));
                truck.setCapacity(resultSet.getInt(4));
                truck.setDriverName(resultSet.getString(5));
//                truck.toString();
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return truck;
    }
    public void updateTruck(Truck truck) {
        String sql = "update truck set name = ?, model = ?, capacity = ?, driver_name = ? where id = ?";
        try {
            Connection connection = ConnectionDetails.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, truck.getName());
            preparedStatement.setString(2, truck.getModel());
            preparedStatement.setInt(3, truck.getCapacity());
            preparedStatement.setString(4, truck.getDriverName());
            preparedStatement.setInt(5, truck.getId());
            int updated = preparedStatement.executeUpdate();
            System.out.println("Rows updated: " +updated);
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public List<Truck> getAllTruck() {
        List<Truck> trucks = new ArrayList<Truck>();
        String sql = "select * from truck";
        try {
            Connection connection = ConnectionDetails.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while(resultSet.next()) {
                Truck truck = new Truck();
                truck.setId(resultSet.getInt(1));
                truck.setName(resultSet.getString(2));
                truck.setModel(resultSet.getString(3));
                truck.setCapacity(resultSet.getInt(4));
                truck.setDriverName(resultSet.getString(5));
                trucks.add(truck);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return trucks;
    }
    public void deleteTruck(int id) {
        String sql = "delete from truck where id = ?";
        try {
            Connection connection = ConnectionDetails.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            int affectedRow = preparedStatement.executeUpdate();
            System.out.println("Rows affected: " +affectedRow);
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
