package co.istad.jdbc.dao;

import co.istad.jdbc.model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDao {

    // 1. Operation: Insert a new record into database
    // 2. Expected return value -> affected row number
    // 3. Parameters
    int save(Product product) throws SQLException;
    int deleteById(Integer id) throws SQLException;

    // 1. Operation: Read all records from database
    // 2. Expected return value
    // 3. Parameters
    List<Product> findAll() throws SQLException;

}
