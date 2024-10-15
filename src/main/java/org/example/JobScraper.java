package org.example;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JobScraper {
    private String siteUrl;

    public JobScraper(String siteUrl) {
        this.siteUrl = siteUrl;
    }

    public List<Job> scrapeJobs() {
        List<Job> jobList = new ArrayList<>();
        try {
            Document doc = Jsoup.connect(siteUrl).get();

            // Select all rows in the table that contain job listings
            Elements jobRows = doc.select("tr");

            for (Element row : jobRows) {
                // Select job title from the second <td> and company name from the fourth <td>
                Element jobTitleElement = row.select("td:nth-of-type(2) a.vip").first();
                Element companyNameElement = row.select("td:nth-of-type(4) a").first();

                if (jobTitleElement != null && companyNameElement != null) {
                    String jobTitle = jobTitleElement.text();  // Job title
                    String companyName = companyNameElement.text();  // Company name
                    String jobUrl = "https://jobs.ge" + jobTitleElement.attr("href");  // Job URL

                    System.out.println("\nJob Title: " + jobTitle);
                    System.out.println("Company Name: " + companyName);
                    System.out.println("Job URL: " + jobUrl);
                    System.out.println("----------------------------");

                    // Get the job description from the job URL
                    Document jobPage = Jsoup.connect(jobUrl).get();
                    String jobDescription = getDescription(jobPage);

                    // Check if an English version of the job is available
                    Element englishVersion = jobPage.selectFirst("a:contains(ინგლისურ ენაზე)");
                    if (englishVersion != null) {
                        String englishLink = "https://jobs.ge" + englishVersion.attr("href");
                        jobPage = Jsoup.connect(englishLink).get();
                        jobDescription = getDescription(jobPage);
                    }

                    jobList.add(new Job(jobTitle, companyName, jobUrl, jobDescription));
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return jobList;
    }


    private String getDescription(Document jobPage) {
        Element jobDiv = jobPage.select("#job").first();

        String jobDescription = jobPage.select("div#job > table:first-of-type > tbody:first-of-type > tr:first-of-type > td, " +
                        "div#job > table:first-of-type > tbody:first-of-type > tr:first-of-type > td > table:nth-of-type(2) > tbody:first-of-type > tr:last-child > td")
                .html() // Get the inner HTML
                .replaceAll("<br\\s*/?>", "\n") // Replace <br> with new lines
                .replaceAll("<b>(.*?)</b>", "$1") // Remove <b> tags while keeping the text
                .trim();

//        Remove unnecessary html structure from description
        String startMarker = "<td style=\"padding-top:30px; padding-bottom:40px;\">";
        String endMarker = "</td>";
        int startIndex = jobDescription.indexOf(startMarker);
        int endIndex;
        if (startIndex != -1) {
            startIndex += startMarker.length();
            endIndex = jobDescription.indexOf(endMarker, startIndex);
            if (endIndex != -1) {
                return jobDescription.substring(startIndex, endIndex);
            }
        }
        System.out.println("............" + jobDescription);

        return jobDescription;
    }

    public String extractEmail(String jobDescription) {
        Document doc = Jsoup.parse(jobDescription);
        Element link = doc.selectFirst("a");

        return link != null ? link.text() : "";
    }
}
