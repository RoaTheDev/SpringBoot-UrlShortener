package io.roa.urlshortener.DTO;

import lombok.Getter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class ApiResponse<T> {

    private final boolean success;
    private final T data;
    private final Map<String, List<String>> errors;

    public ApiResponse(T data) {
        this.data = data;
        this.success = true;
        this.errors = new HashMap<>();
    }

    public ApiResponse(Map<String, List<String>> errors) {
        this.data = null;
        this.success = false;
        this.errors = errors;
    }

    public ApiResponse<T> success(T data) {
        return new ApiResponse<>(data);
    }

    public ApiResponse<T> fail(Map<String, List<String>> errors) {
        return new ApiResponse<>(errors);
    }

}
