
package com.network.dpi.model;

import jakarta.persistence.*;

@Entity
public class PacketLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sourceIp;
    private String destinationIp;
    private int sourcePort;
    private int destinationPort;
    private String protocol;
    private int packetSize;
    private boolean suspicious;

    public PacketLog() {}

    public PacketLog(String sourceIp, String destinationIp, int sourcePort, int destinationPort, String protocol, int packetSize, boolean suspicious) {
        this.sourceIp = sourceIp;
        this.destinationIp = destinationIp;
        this.sourcePort = sourcePort;
        this.destinationPort = destinationPort;
        this.protocol = protocol;
        this.packetSize = packetSize;
        this.suspicious = suspicious;
    }

    public Long getId() { return id; }
    public String getSourceIp() { return sourceIp; }
    public String getDestinationIp() { return destinationIp; }
    public int getSourcePort() { return sourcePort; }
    public int getDestinationPort() { return destinationPort; }
    public String getProtocol() { return protocol; }
    public int getPacketSize() { return packetSize; }
    public boolean isSuspicious() { return suspicious; }

    public void setSourceIp(String sourceIp) { this.sourceIp = sourceIp; }
    public void setDestinationIp(String destinationIp) { this.destinationIp = destinationIp; }
    public void setSourcePort(int sourcePort) { this.sourcePort = sourcePort; }
    public void setDestinationPort(int destinationPort) { this.destinationPort = destinationPort; }
    public void setProtocol(String protocol) { this.protocol = protocol; }
    public void setPacketSize(int packetSize) { this.packetSize = packetSize; }
    public void setSuspicious(boolean suspicious) { this.suspicious = suspicious; }
}
