package services;

import models.Platform;
import repositories.RepositoryInterface;

import java.util.List;

public class PlatformService implements ServiceInterface<Platform> {
    private final RepositoryInterface<Platform> platformRepository;

    public PlatformService(RepositoryInterface<Platform> platformRepository) {
        this.platformRepository = platformRepository;
    }

    @Override
    public void create(Platform platform) {
        platformRepository.create(platform);
    }

    @Override
    public Platform getById(int id) {
        return platformRepository.getById(id);
    }

    @Override
    public List<Platform> getAll() {
        return platformRepository.getAll();
    }

    @Override
    public void update(Platform platform) {
        platformRepository.update(platform);
    }

    @Override
    public void delete(int id) {
        platformRepository.delete(id);
    }
}