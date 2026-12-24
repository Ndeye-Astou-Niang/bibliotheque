package org.example.modele;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@NamedQueries({
        @NamedQuery(
                name = "Livre.getAll",
                query = "select l from Livre l join fetch l.auteur"
        )
})

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String isbn;
    private int anneePublication;
    private boolean disponible;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auteur_id", nullable = false)
    private Auteur auteur;
}
