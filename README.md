# Port Scanner - Java Cybersecurity Tool

🔒 Ferramenta de varredura de portas desenvolvida em Java para fins educacionais em cybersecurity.

## 📋 Descrição

Este scanner identifica portas abertas em um endereço IP específico, auxiliando em:
- Auditoria de segurança de rede
- Identificação de serviços expostos
- Análise de vulnerabilidades
- Aprendizado de conceitos de networking e segurança

## ⚠️ Aviso Legal

**Use apenas em sistemas que você possui ou tem autorização explícita para testar.**
Varredura de portas em sistemas de terceiros sem permissão é ilegal.

## 🚀 Requisitos

- Java 11 ou superior
- Maven 3.6+

## 🛠️ Instalação

```bash
# Navegue até o diretório do projeto
cd port-scanner-java

# Compile o projeto
mvn clean package
```

## 💻 Uso

### Scan de portas comuns (localhost)
```bash
java -jar target/port-scanner-1.0.0.jar 127.0.0.1
```

### Scan com timeout personalizado
```bash
java -jar target/port-scanner-1.0.0.jar 192.168.1.1 2000
```

### Executar diretamente com Maven
```bash
mvn exec:java -Dexec.mainClass="com.healer.portscanner.PortScanner" -Dexec.args="127.0.0.1"
```

## 📊 Portas Verificadas

O scanner verifica as seguintes portas comuns:

| Porta | Serviço  | Porta | Serviço     |
|-------|----------|-------|-------------|
| 21    | FTP      | 445   | SMB         |
| 22    | SSH      | 993   | IMAPS       |
| 23    | Telnet   | 995   | POP3S       |
| 25    | SMTP     | 3306  | MySQL       |
| 53    | DNS      | 3389  | RDP         |
| 80    | HTTP     | 5432  | PostgreSQL  |
| 110   | POP3     | 8080  | HTTP Alt    |
| 143   | IMAP     | 8443  | HTTPS Alt   |
| 443   | HTTPS    |       |             |

## 🔧 Customização

### Adicionar mais portas
Edite o array `COMMON_PORTS` em `PortScanner.java`:

```java
private static final int[] COMMON_PORTS = {
    21, 22, 23, // ... suas portas adicionais
};
```

### Ajustar timeout
O timeout padrão é 1000ms. Aumente para redes lentas:

```bash
java -jar target/port-scanner-1.0.0.jar 192.168.1.1 5000
```

## 📚 Conceitos de Cybersecurity

### O que é Port Scanning?
Port scanning é a técnica de enviar pacotes para portas específicas em um host
para determinar quais estão abertas, fechadas ou filtradas.

### Por que portas abertas são importantes?
Cada porta aberta representa um serviço potencialmente executando:
- **Porta 22 (SSH)**: Acesso remoto seguro
- **Porta 80/443 (HTTP/HTTPS)**: Servidor web
- **Porta 3306 (MySQL)**: Banco de dados exposto

### Boas Práticas
1. Mantenha apenas portas necessárias abertas
2. Use firewalls para restringir acesso
3. Monitore logs de conexão regularmente
4. Atualize serviços expostos

## 📁 Estrutura do Projeto

```
port-scanner-java/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── healer/
│                   └── portscanner/
│                       └── PortScanner.java
├── pom.xml
└── README.md
```

## 🤝 Contribuição

Contribuições são bem-vindas! Sinta-se à vontade para:
- Reportar bugs
- Sugerir melhorias
- Adicionar novas funcionalidades

## 📄 Licença

MIT License - Use livremente para aprendizado e projetos pessoais.

## 👨‍💻 Autor

Desenvolvido por Healer como parte de estudos em Java e Cybersecurity.

---

**🎯 Próximos passos:** Experimente o `password-analyzer` e `network-sniffer`!