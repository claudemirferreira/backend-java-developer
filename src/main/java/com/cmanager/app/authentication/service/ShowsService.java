package com.cmanager.app.authentication.service;

import com.cmanager.app.integration.client.ShowsClient;
import com.cmanager.app.integration.dto.ShowsRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ShowsService {

    private final ShowsClient showsClient;

    public ShowsRequestDTO getShowByName(String showName) {
        ShowsRequestDTO dto = showsClient.getShow(showName, "episodes");
        return dto;
    }

}
