package id.taufiq.pasardana_mcp.service;

import id.taufiq.pasardana_mcp.model.entity.Stock;
import id.taufiq.pasardana_mcp.repository.StockRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PasardanaService {
    private final StockRepository stockRepository;

    public PasardanaService(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    @Tool(name = "findAllStock", description = "Get all stocks")
    public List<Stock> findAllStock() {
        return stockRepository.findAllStocks();
    }
}
