package cl.empresa.proyecto.repository;

import cl.empresa.proyecto.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    Optional<RoleEntity> findByNameAndDeletedAtIsNull(String name);
    boolean existsByNameAndDeletedAtIsNull(String name);
    List<RoleEntity> findByDeletedAtIsNull();
}
