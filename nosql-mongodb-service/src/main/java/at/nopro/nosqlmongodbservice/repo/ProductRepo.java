package at.nopro.nosqlmongodbservice.repo;

import at.nopro.nosqlmongodbservice.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepo extends MongoRepository<Product,Integer> {
}
