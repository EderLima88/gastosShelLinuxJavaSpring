# Controle Financeiro (Projeto Gastos)

Este projeto é uma API em Spring Boot para gerenciamento de gastos mensais, contando com rotinas automatizadas de exportação de relatórios em formato `.txt` e limpeza automática de banco de dados H2.

## 🛠️ Infraestrutura e Tecnologias
* Java 21 / Spring Boot 4
* Banco de Dados H2 (Modo Arquivo com `AUTO_SERVER=TRUE`)
* Redirecionamento seguro via Túnel SSH
* Hospedado em Servidor Linux dedicado


## 🔄 Resiliência e Automação (Serviço Systemd)

Para garantir que a aplicação retorne automaticamente após quedas de energia, reinicializações ou hibernações do PC Positivo, o sistema foi configurado como um serviço nativo do Linux através do arquivo `/etc/systemd/system/gastos.service`.

O gerenciador monitora a aplicação em segundo plano, aplicando fuso horário corrigido e regras de reinicialização automática (`Restart=always`).

### Comandos de Gerenciamento:
* **Iniciar o sistema:** `sudo systemctl start gastos.service`
* **Parar o sistema:** `sudo systemctl stop gastos.service`
* **Reiniciar o sistema (Aplicar atualizações):** `sudo systemctl restart gastos.service`
* **Verificar o status em tempo real (Ver se está Running):** `sudo systemctl status gastos.service`


### Comandos de Monitoramento de Rede e Processos
* **Túnel SSH (Executar no Fedora Pessoal):** `ssh -L 9000:127.0.0.1:8080 eder2@192.168.15.13`
* **Acessar Console H2 no navegador do Fedora:** [http://localhost:9000/h2-console](http://localhost:9000/h2-console)
* **Verificar se a aplicação está na porta 8080:** `sudo lsof -i :8080`
* **Limpar a porta 8080 em caso de travamentos:** `sudo fuser -k 8080/tcp`
* **Acompanhar logs em tempo real:** `tail -f /home/eder2/gastos.log`
* **Reiniciar placa de rede travada pós-hibernação:** `sudo systemctl restart NetworkManager`



### Relatorio mensal automático
* **A aplicação gera um relatório mensal automatico em .txt com os gastos do mês e salva na raiz:**
* **Exemplo:** `home/eder2/gastos_exportados_2026-05.txt`

### Print da tela do App
<div align="center">
  <img src="imagens/app-gasto.jpg" width="33%" alt="Tela do Sistema">
</div>

