package com.abieldev.cinematch.service;

import com.abieldev.cinematch.client.GeminiFeignClient;
import com.abieldev.cinematch.entity.FilmEntity;
import com.abieldev.cinematch.entity.UserEntity;
import com.abieldev.cinematch.model.dto.GeminiDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class GeminiService
{
    private final GeminiFeignClient geminiFeignClient;
    private final UserService userService;
    private final FilmService filmService;

    public String askingGemini(String question)
    {
        GeminiDTO.APIRequest request = getApiRequest(question);

        GeminiDTO.APIResponse response = geminiFeignClient.askGemini(request);
        return response.getListOfCandidate().getFirst().getContent().getListOfParts().getFirst().getText();
    }

    public GeminiDTO.Answer askRecommendation(String question, Long userId)
    {
        UserEntity user = userService.getUserById(userId);

        StringBuilder hobbyBuilder = new StringBuilder();
        hobbyBuilder.append(String.join(",", user.getHobbies()));

        StringBuilder filmBuilder = new StringBuilder();
        filmBuilder.append(filmService.getAllFilm().stream().map(FilmEntity::getTitle).collect(Collectors.joining(", ")));

        String endQuestion = hobbyBuilder.toString().isEmpty() ? question :
                "Berdasarkan database film yang saya berikan dibawah :"
                + "\n" + filmBuilder
                + "\n" + "dan hobby sebagai berikut"
                + ": " + hobbyBuilder
                + "\nRekomendasikan 3 film menarik dengan genre yang sesuai"
                + "\nFormatkan hasil dalam JSON dengan field title, genre, dan year"
                + "\n" + "JANGAN AMBIL FILM SELAIN DARI LIST DIATAS";

        GeminiDTO.APIRequest request = getApiRequest(endQuestion);

        GeminiDTO.APIResponse response = geminiFeignClient.askGemini(request);

        String answer = response.getListOfCandidate().getFirst().getContent().getListOfParts().getFirst().getText();

        log.info(endQuestion);

        return GeminiDTO.Answer.builder()
                .answer(answer)
                .modelVersion(null)
                .responseId(null)
                .build();
    }

    private static GeminiDTO.APIRequest getApiRequest(String question) {
        return GeminiDTO.APIRequest.builder()
                .listOfContent(
                        List.of(
                                GeminiDTO.Content.builder()
                                        .listOfParts(
                                                List.of(
                                                        GeminiDTO.Part.builder()
                                                                .text(question)
                                                                .build()
                                                )
                                        )
                                        .build()
                        )
                )
                .build();
    }
}
