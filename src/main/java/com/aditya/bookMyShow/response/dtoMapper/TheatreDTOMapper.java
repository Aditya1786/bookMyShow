package com.aditya.bookMyShow.response.dtoMapper;

import com.aditya.bookMyShow.model.screen.Screen;
import com.aditya.bookMyShow.model.theatre.Theatre;
import com.aditya.bookMyShow.response.dto.TheatreAllDTO;
import com.aditya.bookMyShow.response.dto.TheatreDTO;

public class TheatreDTOMapper {
    public static TheatreDTO toTheatreDTO(Theatre theatre) {
        return new TheatreDTO(
                theatre.getId(),
                theatre.getName(),
                theatre.getScreen().stream().map(ScreenDTOMapper::toScreenDTO).toList()
        );
    }

    public static TheatreAllDTO toTheatreAllDTO(Theatre theatre) {
        return new TheatreAllDTO(
                theatre.getId(),
                theatre.getName(),
                theatre.getScreen().stream().map(Screen::getId).toList());
    }
}
