package org.myassignment.controller;

import org.myassignment.dto.BuildingApiResponse;
import org.myassignment.dto.TimetableApiResponse;
import org.myassignment.service.UosOpenApiService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/uos")
public class UosOpenApiController {
    private final UosOpenApiService uosOpenApiService;
    private final String defaultYear;
    private final String defaultTerm;

    public UosOpenApiController(
            UosOpenApiService uosOpenApiService,
            @Value("${uos.api.year:2026}") String defaultYear,
            @Value("${uos.api.term:20}") String defaultTerm) {
        this.uosOpenApiService = uosOpenApiService;
        this.defaultYear = defaultYear;
        this.defaultTerm = defaultTerm;
    }

    @GetMapping("/buildings")
    public BuildingApiResponse getBuildings() {
        return uosOpenApiService.getBuildings();
    }

    @GetMapping("/timetable")
    public TimetableApiResponse getTimetable(
            @RequestParam(required = false) String year,
            @RequestParam(required = false) String term) {
        return uosOpenApiService.getTimetable(
                year == null || year.isBlank() ? defaultYear : year,
                term == null || term.isBlank() ? defaultTerm : term);
    }
}
