package td1_SOA.demo.soap.gen;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ServerType", propOrder = {"id", "name", "status"})
public class ServerType {
    private Long id;
    private String name;
    private boolean status;

    public ServerType() {}
    public ServerType(Long id, String name, boolean status) {
        this.id = id; this.name = name; this.status = status;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
}

