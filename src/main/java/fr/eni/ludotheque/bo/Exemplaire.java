package fr.eni.demoEntites.bo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "EXEMPLAIRE")
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Exemplaire {

    public enum EtatExemplaire { NEUF, BON, ABIME }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EtatExemplaire etat;

    @Column(nullable = false)
    private boolean disponible;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "jeu_id", nullable = false)
    private Jeu jeu;
}
