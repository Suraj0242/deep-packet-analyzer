
package com.network.dpi.service;

import com.network.dpi.model.PacketLog;
import com.network.dpi.repository.PacketRepository;
import org.pcap4j.core.*;
import org.pcap4j.packet.IpV4Packet;
import org.pcap4j.packet.TcpPacket;
import org.springframework.stereotype.Service;

@Service
public class PacketCaptureService {

    private final PacketRepository repository;

    public PacketCaptureService(PacketRepository repository) {
        this.repository = repository;
    }

    public void startCapture(String interfaceName) throws Exception {

        PcapNetworkInterface nif = Pcaps.getDevByName(interfaceName);

        if (nif == null) {
            throw new RuntimeException("Network interface not found");
        }

        PcapHandle handle = nif.openLive(
                65536,
                PcapNetworkInterface.PromiscuousMode.PROMISCUOUS,
                10
        );

        PacketListener listener = packet -> {

            try {

                if (packet.contains(IpV4Packet.class)) {

                    IpV4Packet ip = packet.get(IpV4Packet.class);

                    String srcIp = ip.getHeader().getSrcAddr().getHostAddress();
                    String dstIp = ip.getHeader().getDstAddr().getHostAddress();

                    String protocol = ip.getHeader().getProtocol().name();

                    int srcPort = 0;
                    int dstPort = 0;

                    if (packet.contains(TcpPacket.class)) {
                        TcpPacket tcp = packet.get(TcpPacket.class);
                        srcPort = tcp.getHeader().getSrcPort().valueAsInt();
                        dstPort = tcp.getHeader().getDstPort().valueAsInt();
                    }

                    boolean suspicious = false;

                    if (dstPort == 23) {
                        suspicious = true;
                    }

                    PacketLog log = new PacketLog(
                            srcIp,
                            dstIp,
                            srcPort,
                            dstPort,
                            protocol,
                            packet.length(),
                            suspicious
                    );

                    repository.save(log);

                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        };

        handle.loop(-1, listener);

    }

}
