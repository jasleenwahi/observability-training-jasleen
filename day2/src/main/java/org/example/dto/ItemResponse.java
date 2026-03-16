package org.example.dto;

public class ItemResponse {

    private String itemId;
    private String status;
    private int processingTimeMs;

    public ItemResponse(String itemId, String status, int processingTimeMs) {
        this.itemId = itemId;
        this.status = status;
        this.processingTimeMs = processingTimeMs;
    }

    public String getItemId() {
        return itemId;
    }

    public String getStatus() {
        return status;
    }

    public int getProcessingTimeMs() {
        return processingTimeMs;
    }
}
