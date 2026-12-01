package com.fastcars.service;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.fastcars.model.SiteContent;
import com.fastcars.repository.SiteContentRepository;

// The editable site texts. A text that was never saved shows its default
@Service
public class SiteContentService {

    private static final Map<String, String> DEFAULTS = new LinkedHashMap<>();

    static {
        DEFAULTS.put("homeIntro", "A fleet of well-kept cars, priced by the day and ready when you are. Pick a city, pick your dates, drive.");
        DEFAULTS.put("contactEmail", "hello@fastcars.ng");
        DEFAULTS.put("contactPhone", "+234 801 234 5678");
        DEFAULTS.put("openingHours", "Mon-Sat, 8:00–19:00 WAT");
        DEFAULTS.put("pickupHubs", "Lagos · Abuja · Port Harcourt");
    }

    private final SiteContentRepository siteContentRepository;

    public SiteContentService(SiteContentRepository siteContentRepository) {
        this.siteContentRepository = siteContentRepository;
    }

    // Every text: the default, replaced by the saved value when there is one
    public Map<String, String> getAll() {
        Map<String, String> result = new LinkedHashMap<>(DEFAULTS);
        for (SiteContent row : siteContentRepository.findAll()) {
            if (result.containsKey(row.getContentKey())) {
                result.put(row.getContentKey(), row.getContentValue());
            }
        }
        return result;
    }

    // Saves only the known keys, so a tampered form cannot add anything else
    public void save(Map<String, String> form) {
        for (String key : DEFAULTS.keySet()) {
            String value = form.get(key);
            if (value != null) {
                siteContentRepository.save(new SiteContent(key, value.trim()));
            }
        }
    }
}