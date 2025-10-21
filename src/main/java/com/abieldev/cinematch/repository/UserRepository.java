package com.abieldev.cinematch.repository;

import com.abieldev.cinematch.entity.UserEntity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long>, JpaSpecificationExecutor<UserEntity>
{
    Optional<UserEntity> findById(Long id);

    boolean existsById(Long id);

    boolean existsByUsername(String username);

    boolean existsByUsernameAndIdNot(String username, Long id);

    static Specification<UserEntity> getSpecification (boolean isActive)
    {
        return (root, query, cb) -> cb.equal(root.get("deleted"), isActive);
    }
}
