package td1_SOA.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import td1_SOA.demo.model.Server;

public interface ServerRepository extends JpaRepository<Server, Long> {
}
