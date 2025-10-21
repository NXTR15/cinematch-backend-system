package com.abieldev.cinematch.controller;

import com.abieldev.cinematch.entity.FilmEntity;
import com.abieldev.cinematch.entity.UserEntity;
import com.abieldev.cinematch.model.request.FilmRequest;
import com.abieldev.cinematch.model.request.UserRequest;
import com.abieldev.cinematch.model.response.FilmResponse;
import com.abieldev.cinematch.model.response.UserResponse;
import com.abieldev.cinematch.service.FilmService;
import com.abieldev.cinematch.service.UserService;
import com.abieldev.responseutilwithglobalerrorspringjwt.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/films")
@RequiredArgsConstructor
public class FilmController
{
    private final FilmService filmService;

    @PostMapping
    public ResponseEntity<?> addFilmHandler(@Valid @RequestBody FilmRequest request)
    {
        FilmEntity film = filmService.addFilm(request);

        return ResponseUtil.buildSingleResponse(
                HttpStatus.CREATED,
                HttpStatus.CREATED.getReasonPhrase(),
                film.toResponse()
        );
    }

    @GetMapping
    public ResponseEntity<?> getAllHandler(
            @RequestParam(required = false, defaultValue = "0") Integer page,
            @RequestParam(required = false, defaultValue = "5") Integer size
    )
    {
        Page<FilmEntity> films = filmService.getAllFilm(page, size);
        Page<FilmResponse> responses = films.map(FilmEntity::toResponse);

        return ResponseUtil.buildPageResponse(
                HttpStatus.OK,
                HttpStatus.OK.getReasonPhrase(),
                responses
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getByIdHander(
            @PathVariable Long id
    )
    {
        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                HttpStatus.OK.getReasonPhrase(),
                filmService.getFilmById(id)
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateFilm(
            @PathVariable Long id,
            @RequestBody Map<String, Object> payload
    )
    {
        FilmEntity film = filmService.updateFilm(id, payload);

        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                HttpStatus.OK.getReasonPhrase(),
                film.toResponse()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(
            @PathVariable Long id
    )
    {
        filmService.deleteFilm(id);

        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                HttpStatus.OK.getReasonPhrase(),
                "Film deleted with id " + id + " deleted successfully"
        );
    }
}
