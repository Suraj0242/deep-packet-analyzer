
package com.network.dpi.controller;

import com.network.dpi.model.PacketLog;
import com.network.dpi.repository.PacketRepository;
import com.network.dpi.service.PacketCaptureService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/packets")
public class PacketController {

    private final PacketRepository repository;
    private final PacketCaptureService captureService;

    public PacketController(PacketRepository repository, PacketCaptureService captureService) {
        this.repository = repository;
        this.captureService = captureService;
    }

    @GetMapping
    public List<PacketLog> getAllPackets() {
        return repository.findAll();
    }

    @GetMapping("/suspicious")
    public List<PacketLog> suspiciousPackets() {
        return repository.findBySuspiciousTrue();
    }

    @PostMapping("/start")
    public String startCapture(@RequestParam("interfaceName") String interfaceName) throws Exception {
        new Thread(() -> {
            try {
                captureService.startCapture(interfaceName);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        return "Packet capture started on interface: " + interfaceName;
    }

}
