package com.xujiajun.qp.model.vo;

public record UserQuery(
        Long userId,
        String query,
        Integer channel
) {
}
