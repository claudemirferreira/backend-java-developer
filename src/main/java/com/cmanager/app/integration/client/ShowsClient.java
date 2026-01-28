package com.cmanager.app.integration.client;

import com.cmanager.app.integration.dto.ShowsRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "tvmazeClient", url = "https://api.tvmaze.com")
public interface ShowsClient {

    @GetMapping("/singlesearch/shows")
    ShowsRequestDTO getShow(@RequestParam("q") String showName,
                            @RequestParam(value = "embed", defaultValue = "episodes") String embed);
}
