package repositories;

import models.Game;

import java.util.ArrayList;
import java.util.List;

public class GameRepository implements RepositoryInterface<Game> {
    private final List<Game> games = new ArrayList<>();
    private int nextId = 1;

    @Override
    public void create(Game game) {
        game.setId(nextId);
        nextId++;
        games.add(game);
    }

    @Override
    public Game getById(int id) {
        for (Game game : games) {
            if (game.getId() == id) {
                return game;
            }
        }
        return null;
    }

    @Override
    public List<Game> getAll() {
        return games;
    }

    @Override
    public void update(Game game) {
        for (int i = 0; i < games.size(); i++) {
            if (games.get(i).getId() == game.getId()) {
                games.set(i, game);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        for (int i = 0; i < games.size(); i++) {
            if (games.get(i).getId() == id) {
                games.remove(i);
                return;
            }
        }
    }
}