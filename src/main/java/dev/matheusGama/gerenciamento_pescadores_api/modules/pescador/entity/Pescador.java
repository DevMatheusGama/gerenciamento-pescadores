package dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.entity;

import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.entity.Parcela;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDateTime;
import java.util.*;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Pescador {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String nome;

    @CPF
    @Column(unique = true)
    private String cpf;

    private String contato;

    @OneToOne(mappedBy = "pescador", cascade = CascadeType.ALL)
    private Endereco endereco;

    private String observacao;

    private LocalDateTime dataCadastro;

    @OneToMany(mappedBy = "pescador", cascade = CascadeType.ALL)
    private List<Parcela> parcelas = new ArrayList<>();
}
