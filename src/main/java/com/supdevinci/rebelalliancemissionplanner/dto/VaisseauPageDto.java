package com.supdevinci.rebelalliancemissionplanner.dto;

import java.util.List;

public record VaisseauPageDto(int count, String next, String previous, List<StarshipDto> results) {

    public record StarshipDto(String name, String passengers, String url) {
    }
}
