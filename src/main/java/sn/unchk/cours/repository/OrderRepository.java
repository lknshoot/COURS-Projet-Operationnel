package sn.unchk.cours.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.cours.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
