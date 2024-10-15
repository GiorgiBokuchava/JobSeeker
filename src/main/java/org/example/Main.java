package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        String jobSiteUrl = "https://www.jobs.ge/?page=1&q=&cid=6&lid=&jid=";
        String keywordsFile = "PATH TO KEYWORDS FILE";
        String emailUsername = "exmple@gmail.com";
        String emailPassword = "password"; // App mail from gmail

        JobScraper scraper = new JobScraper(jobSiteUrl);
        KeywordsFilter keywordsFilter = new KeywordsFilter(keywordsFile);
        SendEmail sendEmail = new SendEmail(emailUsername, emailPassword);

        List<Job> jobList = scraper.scrapeJobs();
        for (Job job : jobList) {
            List<String> foundKeywords = keywordsFilter.findKeywordsInDescription(job.getJobDescription());
            if (!foundKeywords.isEmpty()) {
                System.out.println("Keywords found: " + foundKeywords);
//                System.out.println(job);

                // Send email (you can prompt for mass-send or review here)
                String emailRecipient = scraper.extractEmail(job.getJobDescription());
                String emailSubject = "Job Match Found: " + job.getJobTitle();
                String emailBody = "Job URL: " + job.getJobUrl() + "\nKeywords found: " + foundKeywords;
//                sendEmail.sendEmail("recipient@gmail.com", emailSubject, emailBody);
//                emailService.sendEmail(emailRecipient, emailSubject, emailBody);
                break;
            }
        }
    }
}
