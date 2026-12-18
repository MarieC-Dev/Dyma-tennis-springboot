package com.dyma.tennis.controllers;

import com.dyma.tennis.Player;
import com.dyma.tennis.PlayerToSave;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class PlayerControllerEndToEndTest {

    @Autowired
    private RestTestClient restTestClient;

    @Test
    public void shouldCreatePlayer() {
        // Given
        PlayerToSave playerToCreate = new PlayerToSave(
                "Carlos",
                "Alcaraz",
                LocalDate.of(2003, Month.MAY, 5),
                4500
        );

        // When / Then
        restTestClient.post()
                .uri("/players")
                .body(playerToCreate)
                .exchange()
                .expectBody(Player.class)
                .value(player -> {
                    assertThat(player.lastName()).isEqualTo("Alcaraz");
                    assertThat(player.rank().position()).isEqualTo(2);
                });
    }

    @Test
    public void shouldFailToCreatePlayer_WhenPlayerToCreateIsInvalid() {
        // Given : le nom de famille est null
        PlayerToSave playerToCreate = new PlayerToSave(
                "Carlos",
                null,
                LocalDate.of(2003, Month.MAY, 5),
                4500
        );

        // When / Then
        restTestClient.post()
                .uri("/players")
                .body(playerToCreate)
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    public void shouldUpdatePlayerRanking() {
        // Given
        PlayerToSave playerToUpdate = new PlayerToSave(
                "Rafael",
                "NadalTest",
                LocalDate.of(1986, Month.JUNE, 3),
                1000
        );

        // When / Then
        restTestClient.put()
                .uri("/players")
                .body(playerToUpdate)
                .exchange()
                .expectBody(Player.class)
                .value(player -> {
                    assertThat(player.lastName()).isEqualTo("NadalTest");
                    assertThat(player.rank().position()).isEqualTo(3);
                });
    }

    @Test
    public void shouldDeletePlayer() {
        // When
        restTestClient.delete()
                .uri("/players/{lastName}", "djokovictest")
                .exchange();

        // Then : on relit la liste complète
        restTestClient.get()
                .uri("/players")
                .exchange()
                .expectBody(new ParameterizedTypeReference<List<Player>>() {})
                .value(players -> assertThat(players)
                        .extracting("lastName", "rank.position")
                        .containsExactly(
                                tuple("NadalTest", 1),
                                tuple("FedererTest", 2)
                        ));
    }
}
