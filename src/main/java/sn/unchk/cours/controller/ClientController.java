package sn.unchk.cours.controller;


import org.springframework.web.bind.annotation.*;
import sn.unchk.cours.entity.Client;
import sn.unchk.cours.service.ClientService;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {
    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @GetMapping
    public List<Client> all() { return  service.findAll(); }

    @GetMapping("/{id}")
    public Client one(@PathVariable Long id)  { return service.findById(id); }

    @PostMapping
    public Client create(@RequestBody Client c) { return service.save(c); }

    @PutMapping("/{id}")
    public Client update(@PathVariable Long id, @RequestBody
    Client c) { c.setId(id);
    return service.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }



}
