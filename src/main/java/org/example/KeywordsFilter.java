package org.example;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KeywordsFilter {
    private List<String> keywordsToFind;

    public KeywordsFilter(String keywordsFilePath) {
        this.keywordsToFind = loadKeywords(keywordsFilePath);
    }

    private List<String> loadKeywords(String path) {
        List<String> keywordsToFind = new ArrayList<>();
        try (Scanner scnr = new Scanner(new File(path))) {
            while (scnr.hasNextLine()) {
                keywordsToFind.add(scnr.nextLine().trim());
            }
        } catch (IOException e) {
            System.out.println("Could not read keywords from file: " + e.getMessage());
        }
        return keywordsToFind;
    }

    public List<String> findKeywordsInDescription(String description) {
        List<String> foundKeywords = new ArrayList<>();
        for (String keyword : this.keywordsToFind) {
            if (description.toLowerCase().contains(keyword.toLowerCase())) {
                foundKeywords.add(keyword);
            }
        }
        return foundKeywords;
    }
}
