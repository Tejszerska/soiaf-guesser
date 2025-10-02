package com.practice.soiafguesser;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
//DOKOŃCZYĆ
@JsonIgnoreProperties(ignoreUnknown = true)
public record CharacterResponse(String url, String name, String gender, String culture, String born, String died, List<String> titles) {

}
