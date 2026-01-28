package com.cmanager.app.integration.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RequestService {

    private final ShowsClient showsClient;

    public Object getShow(String showName) {
        return showsClient.getShow(showName, "episodes");
    }
}
