package sn.unchk.cours.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.cours.entity.OrderDetails;

public interface OrderDetailsRepository extends JpaRepository<OrderDetails, Long> {
}
