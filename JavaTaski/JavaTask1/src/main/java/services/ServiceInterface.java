package services;

import base.BaseEntity;
import repositories.RepositoryInterface;

public interface ServiceInterface<T extends BaseEntity> extends RepositoryInterface<T> {

}