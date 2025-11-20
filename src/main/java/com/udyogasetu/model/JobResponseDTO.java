package com.udyogasetu.model;

import java.util.List;

public class JobResponseDTO {
    private String jobId;
    private String jobTitle;
    private String employerName;
    private String employerLogo;
    private String employerWebsite;
    private String jobPublisher;
    private String jobEmploymentType;
    private String jobApplyLink;
    private String jobDescription;
    private String jobPostedAt;
    private String jobLocation;
    private String jobCity;
    private String jobState;
    private String jobCountry;
    private String jobGoogleLink;
    private List<ApplyOptionDTO> applyOptions;

    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getEmployerName() { return employerName; }
    public void setEmployerName(String employerName) { this.employerName = employerName; }

    public String getEmployerLogo() { return employerLogo; }
    public void setEmployerLogo(String employerLogo) { this.employerLogo = employerLogo; }

    public String getEmployerWebsite() { return employerWebsite; }
    public void setEmployerWebsite(String employerWebsite) { this.employerWebsite = employerWebsite; }

    public String getJobPublisher() { return jobPublisher; }
    public void setJobPublisher(String jobPublisher) { this.jobPublisher = jobPublisher; }

    public String getJobEmploymentType() { return jobEmploymentType; }
    public void setJobEmploymentType(String jobEmploymentType) { this.jobEmploymentType = jobEmploymentType; }

    public String getJobApplyLink() { return jobApplyLink; }
    public void setJobApplyLink(String jobApplyLink) { this.jobApplyLink = jobApplyLink; }

    public String getJobDescription() { return jobDescription; }
    public void setJobDescription(String jobDescription) { this.jobDescription = jobDescription; }

    public String getJobPostedAt() { return jobPostedAt; }
    public void setJobPostedAt(String jobPostedAt) { this.jobPostedAt = jobPostedAt; }

    public String getJobLocation() { return jobLocation; }
    public void setJobLocation(String jobLocation) { this.jobLocation = jobLocation; }

    public String getJobCity() { return jobCity; }
    public void setJobCity(String jobCity) { this.jobCity = jobCity; }

    public String getJobState() { return jobState; }
    public void setJobState(String jobState) { this.jobState = jobState; }

    public String getJobCountry() { return jobCountry; }
    public void setJobCountry(String jobCountry) { this.jobCountry = jobCountry; }

    public String getJobGoogleLink() { return jobGoogleLink; }
    public void setJobGoogleLink(String jobGoogleLink) { this.jobGoogleLink = jobGoogleLink; }

    public List<ApplyOptionDTO> getApplyOptions() { return applyOptions; }
    public void setApplyOptions(List<ApplyOptionDTO> applyOptions) { this.applyOptions = applyOptions; }
}
