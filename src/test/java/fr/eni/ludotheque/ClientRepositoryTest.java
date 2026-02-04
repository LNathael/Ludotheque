package com.example.demo.repository;

import com.example.demo.domain.Adresse;
import com.example.demo.domain.Client;
import fr.eni.ludotheque.bo.ClientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ClientRepositoryTest {

    
    private ClientRepository clientRepository;

    @Test
    void save_shouldPersistClient_andAdresse() {
        // Arrange
        Adresse adresse = Adresse.builder()
                .rue("10 rue des Lilas")
                .complement("Bat A")
                .codePostal("75000")
                .ville("Paris")
                .pays("France")
                .build();

        Client client = Client.builder()
                .nom("Dupont")
                .prenom("Nath")
                .email("nath.dupont@test.com")
                .telephone("0600000000")
                .adresse(adresse)
                .build();

        // Act
        Client saved = clientRepository.save(client);

        // Assert
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getEmail()).isEqualTo("nath.dupont@test.com"); // getEmail()

        assertThat(Collections.singletonList(saved.getAdresse())).isNotNull();
        assertThat(saved.getAdresse().getId()).isNotNull();
    }

    @Test
    void findById_shouldReturnClient_andEmail() {
        // Arrange
        Client client = Client.builder()
                .nom("Martin")
                .prenom("Alice")
                .email("alice.martin@test.com")
                .telephone("0700000000")
                .build();

        Client saved = clientRepository.save(client);

        // Act
        Client found = clientRepository.findById(saved.getId()).orElseThrow();

        // Assert
        assertThat(found.getId()).isEqualTo(saved.getId());
        assertThat(found.getEmail()).isEqualTo("alice.martin@test.com"); // getEmail()
    }
}
