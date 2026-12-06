package org.myassignment.service;

import org.myassignment.dto.BuildingApiResponse;
import org.myassignment.dto.TimetableApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Service
public class UosOpenApiService {
    private final RestClient restClient;
    private final String buildingUrl;
    private final String timetableUrl;
    private final String apiKey;

    public UosOpenApiService(
            RestClient.Builder builder,
            @Value("${uos.api.building-url}") String buildingUrl,
            @Value("${uos.api.timetable-url}") String timetableUrl,
            @Value("${uos.api.key:}") String apiKey) {
        this.restClient = builder.build();
        this.buildingUrl = buildingUrl;
        this.timetableUrl = timetableUrl;
        this.apiKey = apiKey;
    }

    public BuildingApiResponse getBuildings() {
        requireApiKey();
        try {
            BuildingApiResponse response = restClient.get()
                    .uri(buildingUrl + "?apiKey={apiKey}", apiKey)
                    .retrieve()
                    .body(BuildingApiResponse.class);
            return response == null ? new BuildingApiResponse() : response;
        } catch (RestClientException ex) {
            throw new IllegalStateException("UOS Building API 호출에 실패했습니다: " + ex.getMessage(), ex);
        }
    }

    public TimetableApiResponse getTimetable(String year, String term) {
        requireApiKey();
        if (!"10".equals(term) && !"20".equals(term)) {
            throw new IllegalArgumentException("term은 10(1학기) 또는 20(2학기)이어야 합니다.");
        }
        try {
            TimetableApiResponse response = restClient.get()
                    .uri(timetableUrl + "?apiKey={apiKey}&year={year}&term={term}",
                            apiKey, year, term)
                    .retrieve()
                    .body(TimetableApiResponse.class);
            return response == null ? new TimetableApiResponse() : response;
        } catch (RestClientException ex) {
            throw new IllegalStateException("UOS Timetable API 호출에 실패했습니다: " + ex.getMessage(), ex);
        }
    }

    private void requireApiKey() {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("UOS_API_KEY 환경변수를 설정해주세요.");
        }
    }
}
