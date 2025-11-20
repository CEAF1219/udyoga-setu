package com.udyogasetu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.udyogasetu.model.JobResponseDTO;
import com.udyogasetu.service.JobService;

@Controller
public class JobController {
	
	   @Autowired
	    private JobService jobService;
	
	@GetMapping("/")
	public String homePage() {
		return "index";
	}
	
	@GetMapping("/search-jobs")
	    public String searchJobs(
	            @RequestParam String jobTitle,
	            @RequestParam String jobLocation,
	            @RequestParam(defaultValue = "1") int page, 
	            Model model) {

	        List<JobResponseDTO> jobs = jobService.searchJobs(jobTitle, jobLocation, page, 10);

	        model.addAttribute("jobs", jobs);
	        model.addAttribute("jobTitle", jobTitle);
	        model.addAttribute("jobLocation", jobLocation);
	        model.addAttribute("currentPage", page);
	        return "results";
	    }

	    @GetMapping("/load-more-jobs")
	    @ResponseBody
	    public List<JobResponseDTO> loadMoreJobs(
	            @RequestParam String jobTitle,
	            @RequestParam String jobLocation,
	            @RequestParam int page) {

	        return jobService.searchJobs(jobTitle, jobLocation, page, 10);
	    }
}
