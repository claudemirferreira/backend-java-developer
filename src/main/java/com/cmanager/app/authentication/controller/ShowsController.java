package com.cmanager.app.authentication.controller;

import com.cmanager.app.authentication.service.ShowsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shows")
@Tag(
        name = "ShowsController",
        description = "API de gerenciamento de shows"
)
public class ShowsController {

    private final ShowsService showsService;

    public ShowsController(ShowsService showsService) {
        this.showsService = showsService;
    }

    @Operation(
            summary = "Busca show externo",
            description = "Consulta a API externa de TV shows por nome",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso")
            }
    )
    @PostMapping("/{name}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<Object> getShow(@PathVariable String name) {
        return ResponseEntity.ok(showsService.getShowByName(name));
    }
}
