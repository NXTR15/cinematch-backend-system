package com.abieldev.cinematch.repository;

import com.abieldev.cinematch.entity.FilmEntity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FilmRepository extends JpaRepository<FilmEntity, Long>, JpaSpecificationExecutor<FilmEntity>
{
    Optional<FilmEntity> findById(Long id);
    boolean existsById(Long id);

    static Specification<FilmEntity> getSpecification (boolean isActive)
    {
        return (root, query, cb) -> cb.equal(root.get("deleted"), isActive);
    }
}
