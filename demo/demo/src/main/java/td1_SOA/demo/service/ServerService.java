package td1_SOA.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import td1_SOA.demo.model.Server;
import td1_SOA.demo.repository.ServerRepository;

@Service
public class ServerService {

    private final ServerRepository repository;

    public ServerService(ServerRepository repository) {
        this.repository = repository;
    }

    // Créer un serveur
    public Server createServer(String name) {
        Server server = new Server(name);
        return repository.save(server);
    }

    // Lister tous les serveurs
    public List<Server> getAllServers() {
        return repository.findAll();
    }

    // Renommer un serveur
    public Server renameServer(Long id, String newName) {
        Server server = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serveur non trouvé avec id : " + id));
        server.setName(newName);
        return repository.save(server);
    }

    // Récupérer le statut d’un serveur
    public Boolean getStatus(Long id) {
        Server server = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serveur non trouvé avec id : " + id));
        return server.getStatus();
    }

    // Démarrer un serveur
    public Server startServer(Long id) {
        Server server = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serveur non trouvé avec id : " + id));
        server.setStatus(true);
        return repository.save(server);
    }

    // Arrêter un serveur
    public Server stopServer(Long id) {
        Server server = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serveur non trouvé avec id : " + id));
        server.setStatus(false);
        return repository.save(server);
    }

    // Supprimer un serveur (uniquement si arrêté)
    public void deleteServer(Long id) {
        Server server = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serveur non trouvé avec id : " + id));
        if (Boolean.TRUE.equals(server.getStatus())) {
            throw new RuntimeException("Impossible de supprimer un serveur en cours d'exécution");
        }
        repository.delete(server);
    }
}
