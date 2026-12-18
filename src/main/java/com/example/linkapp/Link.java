package com.example.linkapp;

public class Link {
    private String url;
    private String purpose;
    private int visits;

    public Link(String url, String purpose) {
        this.url = url;
        this.purpose = purpose;
        this.visits = 0;
    }

    public String getUrl() { return url; }
    public String getPurpose() { return purpose; }
    public int getVisits() { return visits; }

    public void incrementVisits() {
        visits++;
    }
}