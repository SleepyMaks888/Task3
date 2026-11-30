package services;

import models.Game;
import repositories.RepositoryInterface;

import java.util.List;

public class GameService implements ServiceInterface<Game> {
    private final RepositoryInterface<Game> gameRepository;

    public GameService(RepositoryInterface<Game> gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Override
    public void create(Game game) {
        gameRepository.create(game);
    }

    @Override
    public Game getById(int id) {
        return gameRepository.getById(id);
    }

    @Override
    public List<Game> getAll() {
        return gameRepository.getAll();
    }

    @Override
    public void update(Game game) {
        gameRepository.update(game);
    }

    @Override
    public void delete(int id) {
        gameRepository.delete(id);
    }


    public String validateYear(int releaseYear) {
        int currentYear = java.time.Year.now().getValue();
        if (releaseYear > currentYear) {
            return "Год выпуска не может быть больше текущего (" + currentYear + ")";
        }
        return null;
    }
}