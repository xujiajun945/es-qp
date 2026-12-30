package com.xujiajun.qp.model.constant;

import lombok.Getter;

@Getter
public enum RedisKey {

    SESSION_MEMORY("qp:session:history:"),
    ;

    private String key;

    RedisKey(String key) {
        this.key = key;
    }

}