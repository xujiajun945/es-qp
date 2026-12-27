package com.xujiajun.qp.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ResponseData {

    private Integer code;

    private String message;

    private Object data;

    public ResponseData() {
        this.code = 200;
        this.message = "success";
    }

    public static ResponseData success(Object data) {
        ResponseData responseData = new ResponseData();
        responseData.setData(data);
        return responseData;
    }

}
