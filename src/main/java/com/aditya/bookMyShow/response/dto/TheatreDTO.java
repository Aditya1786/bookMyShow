package com.aditya.bookMyShow.response.dto;

import java.util.List;

public record TheatreDTO(String theatreId, String name, List<ScreenDTO> screens) {}
