package com.example.linkapp;

import java.util.*;
import java.io.*;

public class LinkManager {

    private ArrayList<Link> links = new ArrayList<>();
    private final String FILE = "links.txt";

    public LinkManager() {
        loadFromFile();
    }

    // ➕ Add link with validation + fraud detection
    public String addLink(String url) {

        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            return "Invalid Link";
        }

        if (detectFraud(url)) {
            return "Fraudulent Link";
        }

        String purpose = detectPurpose(url);

        links.add(new Link(url, purpose));
        saveToFile();

        return "Added";
    }

    public ArrayList<Link> getLinks() {
        return links;
    }

    public void deleteLink(int index) {
        if (index >= 0 && index < links.size()) {
            links.remove(index);
            saveToFile();
        }
    }

    public void visitLink(int index) {
        if (index >= 0 && index < links.size()) {
            links.get(index).incrementVisits();
            saveToFile();
        }
    }

    // 🎯 Purpose detection
    private String detectPurpose(String url) {
        url = url.toLowerCase();

        if (url.contains("edu") || url.contains("wikipedia") || url.contains("coursera"))
            return "Education";

        if (url.contains("youtube") || url.contains("netflix") || url.contains("spotify"))
            return "Entertainment";

        if (url.contains("amazon") || url.contains("flipkart") || url.contains("bank"))
            return "Transaction";

        return "Other";
    }

    // 🚨 Fraud detection
    private boolean detectFraud(String url) {
        url = url.toLowerCase();

        if (url.contains("@") || url.contains("free-money") || url.contains("win-prize"))
            return true;

        return url.length() > 100;
    }

    // 💾 Save to file
    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE))) {
            for (Link l : links) {
                writer.println(l.getUrl() + "|" + l.getPurpose() + "|" + l.getVisits());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 📂 Load from file
    private void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                Link l = new Link(parts[0], parts[1]);

                int visits = Integer.parseInt(parts[2]);
                for (int i = 0; i < visits; i++) {
                    l.incrementVisits();
                }

                links.add(l);
            }
        } catch (Exception e) {
            // first run → file not present
        }
    }
}