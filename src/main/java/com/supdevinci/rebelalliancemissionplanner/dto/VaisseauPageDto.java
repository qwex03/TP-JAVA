package com.supdevinci.rebelalliancemissionplanner.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public record VaisseauPageDto(int count, String next, String previous, List<StarshipDto> results) {

    public record StarshipDto(String name, @JsonProperty("cargo_capacity") String cargoCapacity, String url) {
    }
}
