package at.nopro.sqlpostgresservice.repo;

import at.nopro.sqlpostgresservice.entity.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepo extends CrudRepository<Product,Integer> {
}
