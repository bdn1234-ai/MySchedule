package com.MySchedule.demo.dto.response;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
@Setter
public class BaseResponse<T> {
    private HttpStatusCode status;

    @JsonProperty("success")
    private boolean success;

    @JsonProperty("message")
    private String message;

    @JsonProperty("data")
    private T data;

    public BaseResponse() {
        this.status = HttpStatus.OK;
        this.success = true;
        this.message = "Success";
    }

    public BaseResponse(T data) {
        this();
        this.data = data;
    }

    public BaseResponse(String message) {
        this();
        this.success = false;
        this.message = message;
        this.status = HttpStatus.BAD_REQUEST;
    }

    public BaseResponse(boolean success, T data, HttpStatusCode status, String message) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.status = status;
    }

    public static <T> BaseResponse<T> ok(T data) {
        return new BaseResponse<>(data);
    }

    public static <T> BaseResponse<T> ok() {
        return new BaseResponse<T>().withStatus(HttpStatus.NO_CONTENT);
    }

    public static <T> BaseResponse<T> badRequest(String message) {
        return new BaseResponse<>(false, null, HttpStatus.BAD_REQUEST, message);
    }

    public static <T> BaseResponse<T> notFound(String message) {
        return new BaseResponse<>(false, null, HttpStatus.NOT_FOUND, message);
    }

    public static <T> BaseResponse<T> of(HttpStatusCode status, T data, String message) {
        boolean success = status.is2xxSuccessful();
        return new BaseResponse<>(success, data, status, message);
    }

    public BaseResponse<T> withStatus(HttpStatusCode status) {
        this.status = status;
        return this;
    }

    public BaseResponse<T> withMessage(String message) {
        this.message = message;
        return this;
    }

    public BaseResponse<T> withSuccess(boolean success) {
        this.success = success;
        return this;
    }

    public BaseResponse<T> withData(T data) {
        this.data = data;
        return this;
    }
}
