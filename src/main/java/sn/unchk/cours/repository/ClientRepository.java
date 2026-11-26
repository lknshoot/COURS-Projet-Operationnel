package sn.unchk.cours.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.cours.entity.Client;
public interface ClientRepository extends JpaRepository<Client, Long>{
}
