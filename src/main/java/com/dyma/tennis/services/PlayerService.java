package com.dyma.tennis.services;

import com.dyma.tennis.Player;
import com.dyma.tennis.PlayerList;
import com.dyma.tennis.PlayerToSave;
import com.dyma.tennis.Rank;
import com.dyma.tennis.entities.PlayerEntity;
import com.dyma.tennis.repositories.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PlayerService {
    @Autowired
    private PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    // GET all
    public List<Player> getAllPlayers() {
        return playerRepository.findAll().stream()
                .map(playerEntity -> new Player(
                        playerEntity.getFirstName(),
                        playerEntity.getLastName(),
                        playerEntity.getBirthDate(),
                        new Rank(playerEntity.getRank(), playerEntity.getPoints())
                ))
                .sorted(Comparator.comparing(player -> player.rank().position())) // player -> player.getRank()
                .collect(Collectors.toList());
    }
    // ==========================================================================================

    // GET by last name
    public Player getByLastName(String lastName) {
        Optional<PlayerEntity> playerEntityOptional = playerRepository.findOneByLastName(lastName);

        if(playerEntityOptional.isEmpty()) {
            throw new PlayerNotFoundException(lastName);
        }

        PlayerEntity playerEntity = playerEntityOptional.get();

        return new Player(
                playerEntity.getFirstName(),
                playerEntity.getLastName(),
                playerEntity.getBirthDate(),
                new Rank(playerEntity.getRank(), playerEntity.getPoints())
        );
    }
    // ==========================================================================================

    // POST create player
    public Player create(PlayerToSave playerToSave) {
        Optional<PlayerEntity> playerToCreate = playerRepository.findOneByLastName(playerToSave.lastName());

        if(playerToCreate.isPresent()) {
            throw new PlayerAlreadyExistsException(playerToSave.lastName());
        }

        PlayerEntity playerEntity = new PlayerEntity(
            playerToSave.lastName(),
            playerToSave.firstName(),
            playerToSave.birthDate(),
            playerToSave.points(),
            999999999
        );

        playerRepository.save(playerEntity);

        RankingCalculator rankingCalculator = new RankingCalculator(playerRepository.findAll());
        List<PlayerEntity> updatedPlayers = rankingCalculator.getNewPlayerRanking();

        playerRepository.saveAll(updatedPlayers);

        return getByLastName(playerEntity.getLastName());
    }
    // ==========================================================================================

    // PUT update player
    public Player update(PlayerToSave playerToSave) {
        // Check if player existing
        Optional<PlayerEntity> playerToUpdate = playerRepository.findOneByLastName(playerToSave.lastName());

        if(playerToUpdate.isEmpty()) {
            throw new PlayerNotFoundException(playerToSave.lastName());
        }

        playerToUpdate.get().setFirstName(playerToSave.firstName());
        playerToUpdate.get().setBirthDate(playerToSave.birthDate());
        playerToUpdate.get().setPoints(playerToSave.points());

        playerRepository.save(playerToUpdate.get());

        RankingCalculator rankingCalculator = new RankingCalculator(playerRepository.findAll());
        List<PlayerEntity> updatedPlayers = rankingCalculator.getNewPlayerRanking();

        playerRepository.saveAll(updatedPlayers);

        return getByLastName(playerToUpdate.get().getLastName());
    }
    // ==========================================================================================

    // PUT delete player
    public void delete(String lastName) {
        Optional<PlayerEntity> playerToDelete = playerRepository.findOneByLastName(lastName);

        if(playerToDelete.isEmpty()) {
            throw new PlayerNotFoundException(lastName);
        }

        playerRepository.delete(playerToDelete.get());

        RankingCalculator rankingCalculator = new RankingCalculator(playerRepository.findAll());
        List<PlayerEntity> updatedPlayers = rankingCalculator.getNewPlayerRanking();

        playerRepository.saveAll(updatedPlayers);
    }
    // ==========================================================================================

}
