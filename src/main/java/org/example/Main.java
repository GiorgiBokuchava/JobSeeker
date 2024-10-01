package org.example;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.select.Elements;

import javax.xml.transform.Source;
import java.io.File;
import java.io.IOException;
import java.awt.Desktop;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        List<String> keywords = loadKeywords("C:/Users/giorg/Dropbox/PC/Desktop/JobSeeker_Keywords.txt");
        try {
            // Connect to the job listing page (replace with actual URL)
            Document doc = Jsoup.connect("https://www.jobs.ge/?page=1&q=&cid=6&lid=&jid=")
                    .get();

            // Select job titles (assuming they're links with class 'job-title')
            Elements jobLinks = doc.select("tr td a.vip");

            // Loop through each job link and print its details
//            int count = 0;
            for (Element link : jobLinks) {
                String jobTitle = link.text(); // Get the job title
                String jobUrl = "https://jobs.ge" + link.attr("href"); // Get the URL of the job

                System.out.println("Job Title: " + jobTitle);
                System.out.println("Job URL: " + jobUrl);

//                 Visit the job description page
                Document jobPage = Jsoup.connect(jobUrl).get();
                String jobDescription = getJobDescription(jobPage);
//                System.out.println("Job description: " + jobDescription);

                //                 Check if the description contains a specific keyword
                List<String> found = keywordsFound(jobDescription, keywords);
                if (!found.isEmpty()) {
                    System.out.print("Keywords: " + printStringList(found) + "\n");
                    break;
                }

//                openURL(jobUrl); // opens the job url
                System.out.println("--------------------------------\n");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String getJobDescription(Document jobPage) {
        Element jobDiv = jobPage.select("#job").first();

        // Navigate to the job description based on the specified hierarchy
        String jobDescription = jobPage.select("div#job > table:first-of-type > tbody:first-of-type > tr:first-of-type > td, " +
                        "div#job > table:first-of-type > tbody:first-of-type > tr:first-of-type > td > table:nth-of-type(2) > tbody:first-of-type > tr:last-child > td")
                .html() // Get the inner HTML
                .replaceAll("<br\\s*/?>", "\n") // Replace <br> with new lines
                .replaceAll("<b>(.*?)</b>", "$1") // Remove <b> tags while keeping the text
                .trim();

        return jobDescription;
    }

    private static String printStringList(List<String> words) {
        StringBuilder sb = new StringBuilder();
        for(String word : words) {
            sb.append(word + "\t");
        }
        return sb.toString();
    }

    private static List<String> keywordsFound(String jobDescription, List<String> keywords) {
        List<String> found = new ArrayList<>();
        for(String keyword : keywords) {
            if(jobDescription.toLowerCase().contains(keyword)) {
                found.add(keyword);
            }
        }
        return found;
    }

    private static List<String> loadKeywords(String path) {
        List<String> keywords = new ArrayList<>();
        try (Scanner scnr = new Scanner(new File(path))) {
            while (scnr.hasNextLine()) {
                keywords.add(scnr.nextLine().trim());
            }
        } catch (IOException e) {
            System.out.println("Could not read keywords from file: " + e.getMessage());
        }
        return keywords;
    }

    private static void openURL(String url) {
        try {
            Desktop desktop = Desktop.getDesktop();
            if (Desktop.isDesktopSupported() && desktop.isSupported(Desktop.Action.BROWSE)) {
                desktop.browse(new URI(url));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
