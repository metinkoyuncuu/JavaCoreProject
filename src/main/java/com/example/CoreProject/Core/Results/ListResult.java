package com.example.CoreProject.Core.Results;

import java.util.List;

public class ListResult<T> extends DataResult<List<T>> {
    private int totalCount;
    private int pageNumber;
    private int pageSize;

    protected ListResult(List<T> data, boolean success, String message, int totalCount, int pageNumber, int pageSize) {
        super(data, success, message);
        this.totalCount = totalCount;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
    }

    protected ListResult(List<T> data, boolean success, String message) {
        super(data, success, message);
        this.totalCount = data != null ? data.size() : 0;
        this.pageNumber = 1;
        this.pageSize = this.totalCount;
    }

    public int getTotalCount() {
        return totalCount;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public int getPageSize() {
        return pageSize;
    }

    public int getTotalPages() {
        return pageSize > 0 ? (int) Math.ceil((double) totalCount / pageSize) : 0;
    }

    public boolean hasNextPage() {
        return pageNumber < getTotalPages();
    }

    public boolean hasPreviousPage() {
        return pageNumber > 1;
    }

    public static <T> ListResult<T> success(List<T> data) {
        return new ListResult<>(data, true, null);
    }

    public static <T> ListResult<T> success(List<T> data, String message) {
        return new ListResult<>(data, true, message);
    }

    public static <T> ListResult<T> success(List<T> data, int totalCount, int pageNumber, int pageSize) {
        return new ListResult<>(data, true, null, totalCount, pageNumber, pageSize);
    }

    public static <T> ListResult<T> success(List<T> data, String message, int totalCount, int pageNumber, int pageSize) {
        return new ListResult<>(data, true, message, totalCount, pageNumber, pageSize);
    }

    public static <T> ListResult<T> errorList(String message) {
        return new ListResult<>(null, false, message);
    }

    public static <T> ListResult<T> errorList(List<String> errors) {
        return new ListResult<>(null, false, String.join(", ", errors));
    }
}
