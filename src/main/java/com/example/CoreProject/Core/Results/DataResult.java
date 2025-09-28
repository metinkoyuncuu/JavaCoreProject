package com.example.CoreProject.Core.Results;

import java.util.List;

public class DataResult<T> extends Result {
    private T data;

    protected DataResult(T data, boolean success, String message, List<String> errors) {
        super(success, message, errors);
        this.data = data;
    }

    protected DataResult(T data, boolean success, String message) {
        super(success, message);
        this.data = data;
    }

    protected DataResult(T data, boolean success) {
        super(success);
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public static <T> DataResult<T> success(T data) {
        return new DataResult<>(data, true);
    }

    public static <T> DataResult<T> success(T data, String message) {
        return new DataResult<>(data, true, message);
    }

    public static <T> DataResult<T> errorData(String message) {
        return new DataResult<>(null, false, message);
    }

    public static <T> DataResult<T> errorData(List<String> errors) {
        return new DataResult<>(null, false, null, errors);
    }

    public static <T> DataResult<T> errorData(String message, List<String> errors) {
        return new DataResult<>(null, false, message, errors);
    }

    public static <T> DataResult<T> errorData() {
        return new DataResult<>(null, false);
    }
}
