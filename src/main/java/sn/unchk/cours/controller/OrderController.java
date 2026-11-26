package sn.unchk.cours.controller;


import org.springframework.web.bind.annotation.*;
import sn.unchk.cours.entity.Order;
import sn.unchk.cours.service.OrderService;
import sn.unchk.cours.dto.OrderRequest;
import java.util.List;


@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<Order> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Order one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public Order create(@RequestBody OrderRequest req) { return  service.create(req); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }

}
