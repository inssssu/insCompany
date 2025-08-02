package bitc.full502.inscompany.domain.repository;

import bitc.full502.inscompany.domain.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {

    boolean existsByUserId(String userId);
}
