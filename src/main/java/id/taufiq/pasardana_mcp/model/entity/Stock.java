package id.taufiq.pasardana_mcp.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("stocks")
public class Stock {
    @Id
    @Column("code")
    private String code;
    @Column("name")
    private String name;
}
