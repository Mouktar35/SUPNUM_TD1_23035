package td1_SOA.demo.soap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import td1_SOA.demo.soap.gen.*;
import td1_SOA.demo.model.Server;
import td1_SOA.demo.service.ServerService;

@Endpoint
public class ServerEndpoint {

    private static final String NAMESPACE = "http://td1_SOA.com/server";

    @Autowired
    private ServerService serverService;

    // Get all servers
    @PayloadRoot(namespace = NAMESPACE, localPart = "getServersRequest")
    @ResponsePayload
    public GetServersResponse getServers(@RequestPayload GetServersRequest req) {
        GetServersResponse resp = new GetServersResponse();
        for (Server s : serverService.getAllServers()) {
            ServerType st = new ServerType(s.getId(), s.getName(), s.getStatus() != null && s.getStatus());
            resp.getServer().add(st);
        }
        return resp;
    }

    // Create server
    @PayloadRoot(namespace = NAMESPACE, localPart = "createServerRequest")
    @ResponsePayload
    public CreateServerResponse createServer(@RequestPayload CreateServerRequest req) {
        td1_SOA.demo.model.Server created = serverService.createServer(req.getName());
        CreateServerResponse resp = new CreateServerResponse();
        resp.setServer(new ServerType(created.getId(), created.getName(), created.getStatus() != null && created.getStatus()));
        return resp;
    }

    // Rename
    @PayloadRoot(namespace = NAMESPACE, localPart = "renameServerRequest")
    @ResponsePayload
    public RenameServerResponse renameServer(@RequestPayload RenameServerRequest req) {
        td1_SOA.demo.model.Server renamed = serverService.renameServer(req.getId(), req.getNewName());
        RenameServerResponse resp = new RenameServerResponse();
        resp.setServer(new ServerType(renamed.getId(), renamed.getName(), renamed.getStatus() != null && renamed.getStatus()));
        return resp;
    }

    // Get status
    @PayloadRoot(namespace = NAMESPACE, localPart = "getStatusRequest")
    @ResponsePayload
    public GetStatusResponse getStatus(@RequestPayload GetStatusRequest req) {
        GetStatusResponse resp = new GetStatusResponse();
        resp.setStatus(serverService.getStatus(req.getId()));
        return resp;
    }

    // Start
    @PayloadRoot(namespace = NAMESPACE, localPart = "startServerRequest")
    @ResponsePayload
    public Object startServer(@RequestPayload StartServerRequest req) {
        serverService.startServer(req.getId());
        return new Object(); // empty response - can be replaced with specific response class
    }

    // Stop
    @PayloadRoot(namespace = NAMESPACE, localPart = "stopServerRequest")
    @ResponsePayload
    public Object stopServer(@RequestPayload StopServerRequest req) {
        serverService.stopServer(req.getId());
        return new Object();
    }

    // Delete
    @PayloadRoot(namespace = NAMESPACE, localPart = "deleteServerRequest")
    @ResponsePayload
    public Object deleteServer(@RequestPayload DeleteServerRequest req) {
        serverService.deleteServer(req.getId());
        return new Object();
    }
}

