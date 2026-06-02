package com.explam.ss10.dto;



public class ApiResponse<T> {
    private String status;
    private int code;
    private T data;
    private Meta meta;

    // Inner class quản lý thông tin phân trang (Pagination)
    public static class Meta {
        private long totalElements;
        private int totalPages;
        private int currentPage;
        private int pageSize;

        public Meta() {}

        public Meta(long totalElements, int totalPages, int currentPage, int pageSize) {
            this.totalElements = totalElements;
            this.totalPages = totalPages;
            this.currentPage = currentPage;
            this.pageSize = pageSize;
        }

        // Getters and Setters
        public long getTotalElements() { return totalElements; }
        public void setTotalElements(long totalElements) { this.totalElements = totalElements; }
        public int getTotalPages() { return totalPages; }
        public void setTotalPages(int totalPages) { this.totalPages = totalPages; }
        public int getCurrentPage() { return currentPage; }
        public void setCurrentPage(int currentPage) { this.currentPage = currentPage; }
        public int getPageSize() { return pageSize; }
        public void setPageSize(int pageSize) { this.pageSize = pageSize; }
    }

    // Constructors
    public ApiResponse() {}

    public ApiResponse(String status, int code, T data, Meta meta) {
        this.status = status;
        this.code = code;
        this.data = data;
        this.meta = meta;
    }

    // Static Factory Method tạo Response thành công có phân trang
    public static <T> ApiResponse<T> success(T data, Meta meta) {
        return new ApiResponse<>("success", 200, data, meta);
    }

    // Static Factory Method tạo Response thành công không phân trang (Xem chi tiết 1 bản ghi)
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>("success", 200, data, null);
    }

    // Static Factory Method tạo Response lỗi
    public static <T> ApiResponse<T> error(int errorCode, T errorMessage) {
        return new ApiResponse<>("error", errorCode, errorMessage, null);
    }

    // Getters and Setters
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
    public Meta getMeta() { return meta; }
    public void setMeta(Meta meta) { this.meta = meta; }
}