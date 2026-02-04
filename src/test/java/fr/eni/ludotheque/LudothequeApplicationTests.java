package fr.eni.ludotheque;

import fr.eni.ludotheque.bo.Client;
import fr.eni.ludotheque.bo.ClientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
class LudothequeApplicationTests {

    @Test
    void contextLoads() {
    }
    @Test
    void findById_shouldReturnClient_whenExists() {
        // Arrange
        Client client = Client.builder()
                .nom("Martin")
                .prenom("Alice")
                .email("alice.martin@test.com")
                .telephone("0700000000")
                .build();

        Client saved = ClientRepository.save(client);
        Long id = saved.getId();

        // Act
        var foundOpt = ClientRepository.findById(id);

        // Assert
        assertThat(foundOpt).isPresent();
        assertThat(foundOpt.get().getClass()).isEqualTo("alice.martin@test.com");
    }
    @Test
    void findById_shouldReturnEmpty_whenNotExists() {
        // Arrange
        long unknownId = 999999L;

        // Act
        var foundOpt = ClientRepository.findById(unknownId);

        // Assert
        assertThat(foundOpt).isEmpty();
    }

}
