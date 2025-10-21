package com.abieldev.cinematch.service;

import com.abieldev.cinematch.entity.FilmEntity;
import com.abieldev.cinematch.entity.GenreEnum;
import com.abieldev.cinematch.entity.UserEntity;
import com.abieldev.cinematch.entity.UserRole;
import com.abieldev.cinematch.model.request.FilmRequest;
import com.abieldev.cinematch.model.response.FilmResponse;
import com.abieldev.cinematch.repository.FilmRepository;
import com.abieldev.cinematch.repository.UserRepository;
import com.abieldev.responseutilwithglobalerrorspringjwt.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
@Slf4j
public class FilmService
{
    private final FilmRepository filmRepository;

    @Transactional(rollbackFor = Exception.class)
    public FilmEntity addFilm(FilmRequest request)
    {
        FilmEntity film = FilmEntity.builder()
                .title(request.getTitle())
                .genre(request.getGenre())
                .year(request.getYear())
                .description(request.getDescription())
                .deleted(false)
                .build();

        return filmRepository.saveAndFlush(film);
    }

    public Page<FilmEntity> getAllFilm(Integer page, Integer size)
    {
        Specification<FilmEntity> activeFilm = Specification.allOf(
                FilmRepository.getSpecification(false)
        );

        Pageable pageable = PageRequest.of(Math.max(page -1, 0), size);

        return filmRepository.findAll(activeFilm, pageable);
    }

    public List<FilmEntity> getAllFilm()
    {
        Specification<FilmEntity> activeFilm = Specification.allOf(
                FilmRepository.getSpecification(false)
        );

        return filmRepository.findAll(activeFilm);
    }

    public FilmEntity getFilmById(Long id)
    {
        FilmEntity foundFilm = filmRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Film not found"));

        if(foundFilm.getDeleted() == true)
        {
            throw new ResourceNotFoundException("Sorry, the film you are looking for is deleted");
        }

        return foundFilm;
    }

    @Transactional(rollbackFor = Exception.class)
    public FilmEntity updateFilm(Long id, Map<String, Object> payload)
    {
        FilmEntity film = getFilmById(id);

        payload.forEach((key, value) -> {
            switch (key)
            {
                case "title":
                    film.setTitle((String) value);
                    break;
                case "genre":
                    film.setGenre(value == null ? null : GenreEnum.valueOf((String) value));
                    break;
                case "year":
                    film.setYear((Integer) value);
                    break;
                case "description":
                    film.setDescription((String) value);
                    break;
                default:
                    throw new ResourceNotFoundException("Sorry, the field " + key + " is not supported");
            }
        });

        return filmRepository.saveAndFlush(film);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteFilm(Long id)
    {
        FilmEntity film = getFilmById(id);
        film.setDeleted(true);
        filmRepository.saveAndFlush(film);
    }
}
