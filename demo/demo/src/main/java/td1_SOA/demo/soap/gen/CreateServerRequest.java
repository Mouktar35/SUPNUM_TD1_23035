package td1_SOA.demo.soap.gen;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(namespace="http://td1_SOA.com/server", name="createServerRequest")
public class CreateServerRequest {
    private String name;
    @XmlElement
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

@XmlRootElement(namespace="http://td1_SOA.com/server", name="createServerResponse")
public class CreateServerResponse {
    private ServerType server;
    @XmlElement
    public ServerType getServer() { return server; }
    public void setServer(ServerType server) { this.server = server; }
}

