package fr.eni.demoEntites.dal;

import fr.eni.demoEntites.bo.Jeu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JeuRepository extends JpaRepository<Jeu, Long> {
}
