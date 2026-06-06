package com.storerating.dto;

import jakarta.validation.constraints.*;

public class RatingRequest {
    @NotNull @Min(1) @Max(5)
    private Integer value;
    @NotNull
    private Long storeId;

    public RatingRequest() {}
    public Integer getValue() { return value; }
    public void setValue(Integer value) { this.value = value; }
    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }
}
