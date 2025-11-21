package td1_SOA.demo;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import td1_SOA.demo.model.Server;
import td1_SOA.demo.service.ServerService;

@SpringBootTest
class ServerServiceTests {

    @Autowired
    private ServerService serverService;

    private Server server1;

    @BeforeEach
    void setup() {
        // Crée un serveur de test avant chaque test
        server1 = serverService.createServer("ServerTest");
    }

    @Test
    void testCreateServer() {
        assertNotNull(server1.getId(), "L'ID ne doit pas être null après création");
        assertEquals("ServerTest", server1.getName(), "Le nom du serveur doit être ServerTest");
        assertFalse(server1.getStatus(), "Le serveur doit être arrêté par défaut");
    }

    @Test
    void testGetAllServers() {
        List<Server> servers = serverService.getAllServers();
        assertTrue(servers.size() > 0, "La liste des serveurs ne doit pas être vide");
    }

    @Test
    void testRenameServer() {
        Server renamed = serverService.renameServer(server1.getId(), "NewName");
        assertEquals("NewName", renamed.getName(), "Le serveur doit être renommé correctement");
    }

    @Test
    void testStartServer() {
        Server started = serverService.startServer(server1.getId());
        assertTrue(started.getStatus(), "Le serveur doit être démarré");
    }

    @Test
    void testStopServer() {
        serverService.startServer(server1.getId());
        Server stopped = serverService.stopServer(server1.getId());
        assertFalse(stopped.getStatus(), "Le serveur doit être arrêté");
    }

    @Test
    void testGetStatus() {
        assertFalse(serverService.getStatus(server1.getId()), "Le serveur doit être arrêté initialement");
        serverService.startServer(server1.getId());
        assertTrue(serverService.getStatus(server1.getId()), "Le serveur doit être démarré");
    }

    @Test
    void testDeleteServer() {
        // Le serveur doit être arrêté pour pouvoir le supprimer
        serverService.stopServer(server1.getId());
        assertDoesNotThrow(() -> serverService.deleteServer(server1.getId()));
    }

    @Test
    void testDeleteRunningServerThrowsException() {
        serverService.startServer(server1.getId());
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            serverService.deleteServer(server1.getId());
        });
        assertEquals("Impossible de supprimer un serveur en cours d'exécution", exception.getMessage());
    }
}
