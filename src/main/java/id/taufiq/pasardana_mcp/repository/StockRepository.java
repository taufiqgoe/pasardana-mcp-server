package id.taufiq.pasardana_mcp.repository;

import id.taufiq.pasardana_mcp.model.entity.Stock;
import org.springframework.data.jdbc.core.JdbcAggregateTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StockRepository {
    private final JdbcAggregateTemplate jdbcAggregateTemplate;

    public StockRepository(JdbcAggregateTemplate jdbcAggregateTemplate) {
        this.jdbcAggregateTemplate = jdbcAggregateTemplate;
    }

    public List<Stock> findAllStocks() {
        return jdbcAggregateTemplate.findAll(Stock.class);
    }
}
