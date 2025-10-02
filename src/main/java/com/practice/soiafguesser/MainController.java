package com.practice.soiafguesser;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(value = "iaf", url = "https://anapioficeandfire.com/")

public interface MainController {
    // ok 2130 postaci

    @GetMapping("/api/characters/{characterId}")
    CharacterResponse getCharacter( @PathVariable("characterId") int characterId  );
}

