java
        package fr.eni.premierprojet;

import fr.eni.demoEntites.bo.Exemplaire;
import fr.eni.demoEntites.bo.Jeu;
import fr.eni.demoEntites.dal.ExemplaireRepository;
import fr.eni.demoEntites.dal.JeuRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@EnableJpaRepositories(basePackages = "fr.eni.demoEntites.dal")
@EntityScan(basePackages = "fr.eni.demoEntites.bo")
class ExemplaireRepositoryTest {

    @Autowired
    private JeuRepository jeuRepository;

    @Autowired
    private ExemplaireRepository exemplaireRepository;

    @Autowired
    private TestEntityManager em;

    @Test
    void save_shouldPersistExemplaire_linkedToJeu() {
        // Arrange
        Jeu jeu = jeuRepository.save(Jeu.builder().titre("7 Wonders").description("Draft de cartes").build());

        Exemplaire ex = Exemplaire.builder()
                .etat(Exemplaire.EtatExemplaire.BON)
                .disponible(true)
                .jeu(jeu)
                .build();

        // Act
        Exemplaire saved = exemplaireRepository.save(ex);
        em.flush();
        em.clear();

        // Assert
        Exemplaire found = exemplaireRepository.findById(saved.getId()).orElseThrow();
        assertThat(found.getId()).isNotNull();
        assertThat(found.isDisponible()).isTrue();
        assertThat(found.getJeu().getTitre()).isEqualTo("7 Wonders");
    }
}
