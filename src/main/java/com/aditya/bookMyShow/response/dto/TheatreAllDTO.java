package com.aditya.bookMyShow.response.dto;

import java.util.List;

public record TheatreAllDTO(
        String id,
        String name,
        List<String> screenIds
) {
}
