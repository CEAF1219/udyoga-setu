package com.udyogasetu.service;

import com.udyogasetu.exception.JobSearchException;
import com.udyogasetu.model.JobResponseDTO;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class JobService {

    private static final Logger logger = LoggerFactory.getLogger(JobService.class);

    private static final String HEADER_API_KEY = "X-RapidAPI-Key";
    private static final String HEADER_API_HOST = "X-RapidAPI-Host";
    private static final String HEADER_ACCEPT = "Accept";

    private final String jobApiUrl;
    private final String jobApiKey;
    private final String jobApiHost;

    private final RestTemplate restTemplate;

    public JobService(
            @Value("${job.api.url}") String jobApiUrl,
            @Value("${job.api.key}") String jobApiKey,
            @Value("${job.api.host}") String jobApiHost
    ) {
        this.jobApiUrl = jobApiUrl;
        this.jobApiKey = jobApiKey;
        this.jobApiHost = jobApiHost;
        this.restTemplate = new RestTemplate();
    }

    /**
     * Fetches job listings from the external API based on query and location.
     *
     * @param query    Job title or keyword to search.
     * @param location Location filter for the job search.
     * @return List of JobResponseDTO containing job details.
     */
    public List<JobResponseDTO> searchJobs(String query, String location, int page, int pageSize) {
        logger.info("Initiating job search for query='{}', location='{}'", query, location);

        if (query == null || query.isBlank() || location == null || location.isBlank()) {
            logger.warn("Invalid job search parameters: query='{}', location='{}'", query, location);
            throw new IllegalArgumentException("Job search query and location must not be empty.");
        }

        try {
            String encodedQuery = URLEncoder.encode(query + " in " + location, StandardCharsets.UTF_8);
            String requestUrl =  jobApiUrl + "?query=" + encodedQuery + "&page=" + page + "&num_pages=1";
     

            HttpHeaders headers = new HttpHeaders();
            headers.set(HEADER_API_KEY, jobApiKey);
            headers.set(HEADER_API_HOST, jobApiHost);
            headers.set(HEADER_ACCEPT, MediaType.APPLICATION_JSON_VALUE);

            HttpEntity<Void> entity = new HttpEntity<>(headers);

            ResponseEntity<String> response = restTemplate.exchange(requestUrl, HttpMethod.GET, entity, String.class);

            if (response.getStatusCode() != HttpStatus.OK) {
                logger.error("Job API returned non-OK status: {}", response.getStatusCode());
                throw new JobSearchException("External job API failed with status: " + response.getStatusCode());
            }

            return parseJobApiResponse(response.getBody());

        } catch (RestClientException e) {
            logger.error("Error occurred while communicating with Job API: {}", e.getMessage(), e);
            throw new JobSearchException("Failed to communicate with Job API.", e);
        } catch (Exception e) {
            logger.error("Unexpected error in searchJobs: {}", e.getMessage(), e);
            throw new JobSearchException("An unexpected error occurred while searching for jobs.", e);
        }
    }

    /**
     * Parses the raw JSON response from the Job API.
     *
     * @param responseBody The raw JSON string returned by the API.
     * @return List of JobResponseDTO
     */
    private List<JobResponseDTO> parseJobApiResponse(String responseBody) {
        if (responseBody == null || responseBody.isBlank()) {
            logger.warn("Received empty response body from Job API.");
            return Collections.emptyList();
        }

        JSONObject jsonResponse = new JSONObject(responseBody);
        JSONArray dataArray = jsonResponse.optJSONArray("data");

        if (dataArray == null || dataArray.isEmpty()) {
            logger.info("No job data found in API response.");
            return Collections.emptyList();
        }

        List<JobResponseDTO> jobList = new ArrayList<>();
        for (int i = 0; i < dataArray.length(); i++) {
            JSONObject job = dataArray.optJSONObject(i);
            if (job == null) continue;

            JobResponseDTO dto = new JobResponseDTO();
            dto.setJobId(job.optString("job_id"));
            dto.setJobTitle(job.optString("job_title"));
            dto.setEmployerName(job.optString("employer_name"));
            dto.setJobLocation(job.optString("job_location"));
            dto.setEmployerLogo(job.optString("employer_logo"));
            dto.setJobDescription(job.optString("job_description"));
            dto.setJobApplyLink(job.optString("job_apply_link"));
            dto.setJobPublisher(job.optString("job_publisher"));

            jobList.add(dto);
        }

        logger.info("Parsed {} job records successfully.", jobList.size());
        return jobList;
    }
}

