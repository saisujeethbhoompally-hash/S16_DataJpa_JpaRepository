package src.main.java.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import src.main.java.entity.UserEntity;

public interface ICustJpaRepository extends JpaRepository<UserEntity,Integer>{

}
