
package com.network.dpi.repository;

import com.network.dpi.model.PacketLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PacketRepository extends JpaRepository<PacketLog, Long> {

    List<PacketLog> findBySuspiciousTrue();

}
