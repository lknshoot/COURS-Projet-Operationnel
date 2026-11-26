package sn.unchk.cours.service;

import org.springframework.stereotype.Service;
import sn.unchk.cours.entity.Client;
import sn.unchk.cours.repository.ClientRepository;

import java.util.List;

@Service
public class ClientService {
    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {this.repo = repo;}

    public List<Client> findAll() {return repo.findAll(); }
    public Client findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new  RuntimeException("Client introuvable : " + id));

    }

    public Client save(Client c) {
        return repo.save(c);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }


}
