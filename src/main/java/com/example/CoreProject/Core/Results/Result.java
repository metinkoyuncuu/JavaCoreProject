package com.example.CoreProject.Core.Results;

import java.util.List;

public class Result {
    private boolean success;
    private String message;
    private List<String> errors;

    protected Result(boolean success, String message, List<String> errors) {
        this.success = success;
        this.message = message;
        this.errors = errors;
    }

    protected Result(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    protected Result(boolean success) {
        this.success = success;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public List<String> getErrors() {
        return errors;
    }

    public static Result success() {
        return new Result(true);
    }

    public static Result success(String message) {
        return new Result(true, message);
    }

    public static Result error() {
        return new Result(false);
    }

    public static Result error(String message) {
        return new Result(false, message);
    }

    public static Result error(List<String> errors) {
        return new Result(false, null, errors);
    }

    public static Result error(String message, List<String> errors) {
        return new Result(false, message, errors);
    }
}
