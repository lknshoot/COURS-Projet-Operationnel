package sn.unchk.cours.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.unchk.cours.dto.OrderLineRequest;
import sn.unchk.cours.dto.OrderRequest;
import sn.unchk.cours.entity.Client;
import sn.unchk.cours.entity.Order;
import sn.unchk.cours.entity.OrderDetails;
import sn.unchk.cours.entity.Product;
import sn.unchk.cours.repository.ClientRepository;
import sn.unchk.cours.repository.OrderRepository;
import sn.unchk.cours.repository.ProductRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final ClientRepository clientRepo;
    private final ProductRepository productRepo;

    public OrderService(OrderRepository orderRepo,
                        ClientRepository clientRepo,
                        ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.clientRepo = clientRepo;
        this.productRepo = productRepo;
    }

    public List<Order> findAll() {
        return orderRepo.findAll();
    }

    public Order findById(Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande introuvable : " + id));
    }

    @Transactional
    public Order create(OrderRequest req) {
        Client client = clientRepo.findById(req.clientId())
                .orElseThrow(() -> new RuntimeException("Client introuvable : " + req.clientId()));

        Order order = new Order();
        order.setDate(LocalDate.now());
        order.setClient(client);

        double total = 0;
        //nombre total d'article de la commande
        int totalQuantity = 0;
        for (OrderLineRequest l : req.lines()) {
            Product p = productRepo.findById(l.productId())
                    .orElseThrow(() -> new RuntimeException("Produit introuvable : " + l.productId()));

            OrderDetails d = new OrderDetails();
            d.setOrder(order);
            d.setProduct(p);
            d.setPrice(p.getPrice());
            d.setQuantite(l.quantite());
            order.getDetails().add(d);

            total += p.getPrice() * l.quantite();
            totalQuantity += l.quantite();
        }
        order.setTotalPrice(total);
        order.setQuantity(totalQuantity);
        return orderRepo.save(order);
    }

    public void delete(Long id) {
        orderRepo.deleteById(id);
    }
}