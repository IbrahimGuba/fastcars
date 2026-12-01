package com.fastcars.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// One editable piece of site text, such as the contact phone. One row per piece
@Entity
@Table(name = "site_content")
public class SiteContent {

    // "key" and "value" are database keywords, so the columns have their own names
    @Id
    @Column(name = "content_key", length = 50)
    private String contentKey;

    @Column(name = "content_value", length = 1000)
    private String contentValue;

    public SiteContent() { }

    public SiteContent(String contentKey, String contentValue) {
        this.contentKey = contentKey;
        this.contentValue = contentValue;
    }

    public String getContentKey() { return contentKey; }
    public String getContentValue() { return contentValue; }
}