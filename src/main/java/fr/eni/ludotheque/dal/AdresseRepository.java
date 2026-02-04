package fr.eni.demoEntites.dal;

import fr.eni.demoEntites.bo.Adresse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdresseRepository extends JpaRepository<Adresse, Integer> {

}
