package com.controlefinanceiro.servico;

import com.controlefinanceiro.modelo.Gasto;
import com.controlefinanceiro.repositorio.GastoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ExportacaoService {

    @Autowired
    private GastoRepository repository;

    // Roda automaticamente às 23h59min59s de todo dia 31
    @Scheduled(cron = "0 0 0 1 * *", zone = "America/Sao_Paulo")
    public void exportarGastosMensais() {
        List<Gasto> listaGastos = repository.findAll();
        
        if (listaGastos.isEmpty()) {
            return;
        }

        // Gera o nome do arquivo com base no ano e mês (Ex: gastos_exportados_2026-05.txt)
        String sufixoData = LocalDate.now().minusMonths(1).format(DateTimeFormatter.ofPattern("yyyy-MM"));
        String nomeArquivo = "/home/eder2/gastos_exportados_" + sufixoData + ".txt";
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
            
            // Cabeçalho para leitura estruturada
            writer.write("DIA;DESCRICAO;VALOR");
            writer.newLine();

            for (Gasto gasto : listaGastos) {
                String linha = gasto.getDia() + ";" + gasto.getDescricao() + ";" + gasto.getValor();
                writer.write(linha);
                writer.newLine();
            }

            System.out.println("Arquivo " + nomeArquivo + " gerado com sucesso");

            // Apagar banco de dados quando mês vira e deixando o relatorio em .txt
            repository.deleteAll(); 
            System.out.println("Banco de dados resetado para o início do novo mês.");
            
        } catch (IOException e) {
            System.err.println("ERRO CRÍTICO: O arquivo falhou e o banco NÃO foi apagado: " + e.getMessage());
        }
    }
}

