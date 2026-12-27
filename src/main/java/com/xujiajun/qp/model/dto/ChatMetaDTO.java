package com.xujiajun.qp.model.dto;

public record ChatMetaDTO(
        String content,
        Integer inputToken,
        Integer outputToken,
        Integer totalToken
) {
}
