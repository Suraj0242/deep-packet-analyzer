package com.network.dpi;

import org.pcap4j.core.*;

public class TestInterfaces {

    public static void main(String[] args) throws Exception {

        for (PcapNetworkInterface nif : Pcaps.findAllDevs()) {
            System.out.println(nif.getName());
            System.out.println(nif.getDescription());
            System.out.println("----------------");
        }

    }
}