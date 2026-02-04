// language: java
package fr.eni.premierprojet;

import fr.eni.demoEntites.bo.Genre;
import fr.eni.demoEntites.bo.Jeu;
import fr.eni.demoEntites.dal.GenreRepository;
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
class JeuGenreRepositoryTest {

    @Autowired
    private JeuRepository jeuRepository;

    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private TestEntityManager em;

    @Test
    void save_shouldPersistJeu_withMultipleGenres() {
        // Arrange
        Genre g1 = genreRepository.save(Genre.builder().libelle("Stratégie").build());
        Genre g2 = genreRepository.save(Genre.builder().libelle("Coopératif").build());

        Jeu jeu = Jeu.builder()
                .titre("Pandemic")
                .description("Sauver le monde ensemble")
                .build();

        jeu.addGenre(g1);
        jeu.addGenre(g2);

        // Act
        Jeu saved = jeuRepository.save(jeu);
        em.flush();
        em.clear();

        // Assert
        Jeu found = jeuRepository.findById(saved.getId()).orElseThrow();
        assertThat(found.getGenres()).hasSize(2);
        assertThat(found.getGenres())
                .extracting(Genre::getLibelle)
                .containsExactlyInAnyOrder("Stratégie", "Coopératif");
    }
}
