package sn.unchk.cours.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.cours.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
