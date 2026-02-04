package fr.eni.premierprojet;

import fr.eni.demoEntites.dal.GenreRepository;
import fr.eni.demoEntites.bo.Genre;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class GenreRepositoryTest {

    @Autowired
    private GenreRepository genreRepository;

    @Test
    void save_shouldPersistGenre() {
        // Arrange
        Genre genre = Genre.builder().libelle("Deckbuilding").build();

        // Act
        Genre saved = genreRepository.save(genre);

        // Assert
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getLibelle()).isEqualTo("Deckbuilding");
    }
}
