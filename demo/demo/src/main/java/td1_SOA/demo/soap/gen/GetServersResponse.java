package td1_SOA.demo.soap.gen;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(namespace="http://td1_SOA.com/server", name="getServersResponse")
public class GetServersResponse {
    private List<ServerType> server = new ArrayList<>();

    @XmlElement(name="server")
    public List<ServerType> getServer() { return server; }
    public void setServer(List<ServerType> server) { this.server = server; }
}
