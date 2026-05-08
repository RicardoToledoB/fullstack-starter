package cl.empresa.proyecto.repository;

import cl.empresa.proyecto.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmailAndDeletedAtIsNull(String email);
    Optional<UserEntity> findByRutAndDeletedAtIsNull(String rut);
    boolean existsByEmailAndDeletedAtIsNull(String email);
    boolean existsByRutAndDeletedAtIsNull(String rut);
    List<UserEntity> findByDeletedAtIsNull();
}
