package com.healer.portscanner;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * Port Scanner - Ferramenta de segurança para varredura de portas abertas
 * 
 * Este scanner identifica portas abertas em um endereço IP específico,
 * útil para auditoria de segurança e identificação de serviços expostos.
 * 
 * @author Healer
 * @version 1.0.0
 */
public class PortScanner {
    
    private final String host;
    private final int timeout;
    private final ExecutorService executor;
    
    // Portas comuns para scan
    private static final int[] COMMON_PORTS = {
        21,    // FTP
        22,    // SSH
        23,    // Telnet
        25,    // SMTP
        53,    // DNS
        80,    // HTTP
        110,   // POP3
        143,   // IMAP
        443,   // HTTPS
        445,   // SMB
        993,   // IMAPS
        995,   // POP3S
        3306,  // MySQL
        3389,  // RDP
        5432,  // PostgreSQL
        8080,  // HTTP Alt
        8443   // HTTPS Alt
    };
    
    public PortScanner(String host, int timeoutMillis) {
        this.host = host;
        this.timeout = timeoutMillis;
        this.executor = Executors.newFixedThreadPool(50);
    }
    
    /**
     * Verifica se uma porta específica está aberta
     */
    public boolean scanPort(int port) {
        try {
            Socket socket = new Socket();
            socket.connect(new InetSocketAddress(host, port), timeout);
            socket.close();
            return true;
        } catch (IOException e) {
            return false;
        } catch (Exception e) {
            System.err.println("Erro ao verificar porta " + port + ": " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Scan assíncrono de múltiplas portas
     */
    public List<Integer> scanPortsAsync(int[] ports) {
        List<Future<PortScanResult>> futures = new ArrayList<>();
        List<Integer> openPorts = new ArrayList<>();
        
        System.out.println("Iniciando scan em " + host + "...");
        System.out.println("Verificando " + ports.length + " portas...\n");
        
        for (int port : ports) {
            futures.add(executor.submit(() -> {
                boolean isOpen = scanPort(port);
                return new PortScanResult(port, isOpen);
            }));
        }
        
        for (Future<PortScanResult> future : futures) {
            try {
                PortScanResult result = future.get();
                if (result.isOpen()) {
                    openPorts.add(result.getPort());
                    String serviceName = getServiceName(result.getPort());
                    System.out.println("✓ Porta " + result.getPort() + 
                                     " ABERTA - " + serviceName);
                }
            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Erro no scan: " + e.getMessage());
            }
        }
        
        return openPorts;
    }
    
    /**
     * Scan de todas as portas em um intervalo
     */
    public List<Integer> scanRange(int startPort, int endPort) {
        List<Integer> ports = new ArrayList<>();
        for (int i = startPort; i <= endPort; i++) {
            ports.add(i);
        }
        return scanPortsAsync(ports.stream().mapToInt(i -> i).toArray());
    }
    
    /**
     * Retorna o nome do serviço comum para uma porta
     */
    private String getServiceName(int port) {
        switch (port) {
            case 21: return "FTP";
            case 22: return "SSH";
            case 23: return "Telnet";
            case 25: return "SMTP";
            case 53: return "DNS";
            case 80: return "HTTP";
            case 110: return "POP3";
            case 143: return "IMAP";
            case 443: return "HTTPS";
            case 445: return "SMB";
            case 993: return "IMAPS";
            case 995: return "POP3S";
            case 3306: return "MySQL";
            case 3389: return "RDP";
            case 5432: return "PostgreSQL";
            case 8080: return "HTTP-Alt";
            case 8443: return "HTTPS-Alt";
            default: return "Desconhecido";
        }
    }
    
    public void shutdown() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
    }
    
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Uso: java PortScanner <host> [timeout_ms]");
            System.out.println("Exemplo: java PortScanner 192.168.1.1 1000");
            System.out.println("\nScan de portas comuns em localhost:");
            System.out.println("java PortScanner 127.0.0.1");
            return;
        }
        
        String host = args[0];
        int timeout = args.length > 1 ? Integer.parseInt(args[1]) : 1000;
        
        System.out.println("========================================");
        System.out.println("   PORT SCANNER - Cybersecurity Tool");
        System.out.println("========================================");
        System.out.println("Alvo: " + host);
        System.out.println("Timeout: " + timeout + "ms");
        System.out.println("========================================\n");
        
        PortScanner scanner = new PortScanner(host, timeout);
        
        try {
            List<Integer> openPorts = scanner.scanPortsAsync(COMMON_PORTS);
            
            System.out.println("\n========================================");
            System.out.println("RESUMO DO SCAN");
            System.out.println("========================================");
            System.out.println("Total de portas verificadas: " + COMMON_PORTS.length);
            System.out.println("Portas abertas: " + openPorts.size());
            
            if (!openPorts.isEmpty()) {
                System.out.println("\nPortas abertas encontradas:");
                for (int port : openPorts) {
                    System.out.println("  - Porta " + port + " (" + 
                                     scanner.getServiceName(port) + ")");
                }
                System.out.println("\n⚠️  ATENÇÃO: Portas abertas podem representar");
                System.out.println("   riscos de segurança se não forem necessárias.");
            } else {
                System.out.println("\n✓ Nenhuma porta aberta nas portas comuns.");
            }
            System.out.println("========================================");
            
        } finally {
            scanner.shutdown();
        }
    }
    
    /**
     * Classe interna para resultados do scan
     */
    private static class PortScanResult {
        private final int port;
        private final boolean open;
        
        public PortScanResult(int port, boolean open) {
            this.port = port;
            this.open = open;
        }
        
        public int getPort() { return port; }
        public boolean isOpen() { return open; }
    }
}