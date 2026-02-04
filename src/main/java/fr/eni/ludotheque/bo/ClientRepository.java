package fr.eni.ludotheque.bo;


import com.example.demo.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
    // save() et findById() sont déjà fournis par JpaRepository
}

