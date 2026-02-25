package org.sabith.ecom;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        ArrayList<Customer> customerArrayList = new ArrayList<>();

        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/thogakade","root","1234");
            PreparedStatement pStm = connection.prepareStatement("SELECT * FROM customer");
            ResultSet resultSet = pStm.executeQuery();

            while (resultSet.next()){
                customerArrayList.add(new Customer(
                        resultSet.getString(1),
                        resultSet.getString(2),
                        resultSet.getString(3),
                        (Date) resultSet.getObject(4),
                        resultSet.getDouble(5),
                        resultSet.getString(6),
                        resultSet.getString(7),
                        resultSet.getString(8),
                        resultSet.getString(9)
                ));
            }

            customerArrayList.forEach(customer -> {
                System.out.println(customer);
            });

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}