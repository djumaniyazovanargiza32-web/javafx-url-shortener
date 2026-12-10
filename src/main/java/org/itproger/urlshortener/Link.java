package org.itproger.urlshortener;

public class Link {
    private int id;
    private String fullUrl;
    private String shortName;

    public Link(int id, String fullUrl, String shortName) {
        this.id = id;
        this.fullUrl = fullUrl;
        this.shortName = shortName;
    }

    public int getId() {
        return id;
    }

    public String getFullUrl() {
        return fullUrl;
    }

    public String getShortName() {
        return shortName;
    }
}
