package fr.eni.demoEntites.dal;

import fr.eni.demoEntites.bo.Personne;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonneRepository extends JpaRepository<Personne, Integer> {

}
