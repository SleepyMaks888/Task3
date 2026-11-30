package repositories;

import models.Platform;

import java.util.ArrayList;
import java.util.List;

public class PlatformRepository implements RepositoryInterface<Platform> {
    private final List<Platform> platforms = new ArrayList<>();
    private int nextId = 1;

    @Override
    public void create(Platform platform) {
        platform.setId(nextId);
        nextId++;
        platforms.add(platform);
    }

    @Override
    public Platform getById(int id) {
        for (Platform platform : platforms) {
            if (platform.getId() == id) {
                return platform;
            }
        }
        return null;
    }

    @Override
    public List<Platform> getAll() {
        return platforms;
    }

    @Override
    public void update(Platform platform) {
        for (int i = 0; i < platforms.size(); i++) {
            if (platforms.get(i).getId() == platform.getId()) {
                platforms.set(i, platform);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        for (int i = 0; i < platforms.size(); i++) {
            if (platforms.get(i).getId() == id) {
                platforms.remove(i);
                return;
            }
        }
    }
}