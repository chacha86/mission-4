package com.back.dto.request;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public record WiseSayingGetRequest(
        Map<String, String> map
) {
    public static Map<String, String> setMap(String command) {
        String replaced = command.replaceFirst("목록\\?","");
        String[] arr = replaced.split("&");
        Map<String, String> map = Arrays.stream(arr)
                .map(part -> part.split("="))
                .filter(bits -> bits.length == 2 && bits[0] != null && bits[1] != null)
                .collect(Collectors.toMap(part -> part[0], part -> part[1]));
        return map;
    }
}
