package co.istad.jdbc.service;

import co.istad.jdbc.model.Product;

import java.util.List;

public interface ProductService {

    void save(Product product);

    void deleteById(Integer id);


    List<Product> findAll();
}
