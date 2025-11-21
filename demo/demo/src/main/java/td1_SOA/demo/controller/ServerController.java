package td1_SOA.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import td1_SOA.demo.model.Server;
import td1_SOA.demo.service.ServerService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/servers")
public class ServerController {

    private final ServerService service;

    public ServerController(ServerService service) {
        this.service = service;
    }

    @PostMapping("/create")
    @Operation(summary = "Créer un nouveau serveur")
    public Server createServer(@RequestParam String name) {
        return service.createServer(name);
    }

    @GetMapping("/all")
    @Operation(summary = "Lister tous les serveurs")
    public List<Server> getAllServers() {
        return service.getAllServers();
    }

    @PutMapping("/{id}/rename")
    @Operation(summary = "Renommer un serveur")
    public Server renameServer(@PathVariable Long id, @RequestParam String name) {
        return service.renameServer(id, name);
    }

    @GetMapping("/{id}/status")
    @Operation(summary = "Récupérer le statut d’un serveur")
    public Boolean getStatus(@PathVariable Long id) {
        return service.getStatus(id);
    }

    @PutMapping("/{id}/start")
    @Operation(summary = "Démarrer un serveur")
    public Server startServer(@PathVariable Long id) {
        return service.startServer(id);
    }

    @PutMapping("/{id}/stop")
    @Operation(summary = "Arrêter un serveur")
    public Server stopServer(@PathVariable Long id) {
        return service.stopServer(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un serveur arrêté")
    public String deleteServer(@PathVariable Long id) {
        service.deleteServer(id);
        return "Serveur supprimé avec succès !";
    }
}
