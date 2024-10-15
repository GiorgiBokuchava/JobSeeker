package org.example;

public class Job {
    private String jobTitle;
    private String companyName;
    private String jobUrl;
    private String jobDescription;

    public Job(String jobTitle, String companyName, String jobUrl, String jobDescription) {
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.jobUrl = jobUrl;
        this.jobDescription = jobDescription;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getCompanyName() { return companyName;}

    public String getJobUrl() {
        return jobUrl;
    }

    public String getJobDescription() {
        return jobDescription;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setJobUrl(String jobUrl) {
        this.jobUrl = jobUrl;
    }

    public void setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
    }

    @Override
    public String toString() {
        return "Job Title: " + getJobTitle() + "\nCompany Name: " + getCompanyName() + "\nJob URL: " + getJobUrl() + "\nJob Description: " + getJobDescription();
    }
}
