package fr.eni.demoEntites.dal;

import fr.eni.demoEntites.bo.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenreRepository extends JpaRepository<Genre, Long> {
}
