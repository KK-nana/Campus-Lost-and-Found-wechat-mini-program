package com.lostfound.backend.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public final class TagUtil {
    private TagUtil() {
    }

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static List<String> normalizeChineseTags(String text) {
        if (text == null || text.isBlank()) return List.of();
        String trimmed = text.trim();

        List<String> tagsFromJson = tryParseJsonArray(trimmed);
        if (!tagsFromJson.isEmpty()) return limitAndDedupe(tagsFromJson);

        String cleaned = trimmed.replaceAll("[\\[\\]\"]", "");
        String[] parts = cleaned.split("[,，\\s/、】【]+");
        List<String> tags = new ArrayList<>();
        for (String part : parts) {
            String t = part.trim();
            if (t.isEmpty()) continue;
            tags.add(t);
        }
        return limitAndDedupe(tags);
    }

    private static List<String> tryParseJsonArray(String text) {
        try {
            JsonNode node = MAPPER.readTree(text);
            if (!node.isArray()) return List.of();
            List<String> tags = new ArrayList<>();
            for (JsonNode item : node) {
                if (item.isTextual()) tags.add(item.asText());
            }
            return tags;
        } catch (Exception e) {
            return List.of();
        }
    }

    private static List<String> limitAndDedupe(List<String> raw) {
        LinkedHashSet<String> set = new LinkedHashSet<>();
        for (String t : raw) {
            String tag = t == null ? "" : t.trim();
            if (tag.isEmpty()) continue;
            if (tag.length() > 20) continue;
            set.add(tag);
            if (set.size() >= 8) break;
        }
        return new ArrayList<>(set);
    }
}

