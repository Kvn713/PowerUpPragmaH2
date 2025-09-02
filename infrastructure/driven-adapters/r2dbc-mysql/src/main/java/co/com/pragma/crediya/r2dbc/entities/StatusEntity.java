package co.com.pragma.crediya.r2dbc.entities;

import lombok.*;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("Status")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class StatusEntity {
    @Column("id_status")
    private Long idStatus;
    private String name;
    private String description;
}

