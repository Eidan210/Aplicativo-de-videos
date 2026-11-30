package com.campus.streamcampus.dto;

public record ReaccionConteoResponse(
        Long videoId,
        long likes,
        long dislikes
) {
}
