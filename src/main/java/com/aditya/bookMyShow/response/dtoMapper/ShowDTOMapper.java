package com.aditya.bookMyShow.response.dtoMapper;

import com.aditya.bookMyShow.model.show.Show;
import com.aditya.bookMyShow.response.dto.ShowDTO;

public class ShowDTOMapper {
    public static ShowDTO toShowDTO(Show show){
        return new ShowDTO(
                show.getId(),
                show.getStartTime(),
                show.getEndTime(),
                show.getTheatre().getId(),
                show.getScreen().getId(),
                show.getMovie().getId()
        );
    }
}
