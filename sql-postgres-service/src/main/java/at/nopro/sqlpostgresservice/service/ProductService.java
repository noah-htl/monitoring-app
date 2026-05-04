package at.nopro.sqlpostgresservice.service;

import at.nopro.sqlpostgresservice.entity.Product;

import java.util.List;

public interface ProductService {

    public Iterable<Product> getProducts();

    public Product addProduct(Product product);

    public Product deleteProduct(int id );

    public Product updateProduct(int id , Product product);
}
