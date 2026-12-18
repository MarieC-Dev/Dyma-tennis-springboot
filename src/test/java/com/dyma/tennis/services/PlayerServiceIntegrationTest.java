package com.dyma.tennis.services;

import com.dyma.tennis.Player;
import com.dyma.tennis.PlayerToSave;
import org.assertj.core.api.Assertions;
import org.assertj.core.groups.Tuple;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class PlayerServiceIntegrationTest {

    @Autowired
    private PlayerService playerService;

    @Test
    public void shouldCreatePlayer() {
        // Given
        PlayerToSave playerToSave = new PlayerToSave(
                "Yannick",
                "Noah",
                LocalDate.of(1960, Month.MAY, 18),
                10000
        );

        // When
        playerService.create(playerToSave);
        Player createdPlayer = playerService.getByLastName(playerToSave.lastName());

        // Then
        Assertions.assertThat(createdPlayer.firstName()).isEqualTo("Yannick");
        Assertions.assertThat(createdPlayer.lastName()).isEqualTo("Noah");
        Assertions.assertThat(createdPlayer.birthDate()).isEqualTo(LocalDate.of(1960, Month.MAY, 18));
        Assertions.assertThat(createdPlayer.rank().points()).isEqualTo(10000);
    }

    @Test
    public void shouldUpdatePlayer() {
        // Given
        PlayerToSave playerToSave = new PlayerToSave(
                "Rafael",
                "NadalTest",
                LocalDate.of(1986, Month.JUNE, 3),
                1000
        );

        // When
        playerService.update(playerToSave);
        Player updatePlayer = playerService.getByLastName(playerToSave.lastName());

        // Then
        Assertions.assertThat(updatePlayer.rank().position()).isEqualTo(3);
    }

    @Test
    public void shouldDeletePlayer() {
        // Given
        String playerToDelete = "DjokovicTest";

        // When
        playerService.delete(playerToDelete);
        List<Player> playersList = playerService.getAllPlayers();

        // Then
        Assertions.assertThat(playersList)
                .extracting("lastName", "rank.position")
                .containsExactly(Tuple.tuple("NadalTest", 1), Tuple.tuple("FedererTest", 2));
                //.containsExactly("NadalTest", "FedererTest");
    }

    @Test
    public void shouldFailToDelete_WhenPlayerDoesNotExist() {
        // Given
        String unknownPlayer = "DoeTest";

        // When / Then
        Exception exception = org.junit.jupiter.api.Assertions.assertThrows(PlayerNotFoundException.class, () -> {
            playerService.getByLastName(unknownPlayer);
        });
        Assertions.assertThat(exception.getMessage()).isEqualTo("Player with last name " + unknownPlayer + " could not be found.");
    }
}
