package com.service.bestride.model;

public class PriceCalculator {
    private Integer startTime;

    private Integer endTime;

    private Integer price;

    public PriceCalculator(Integer startTime, Integer endTime, Integer price) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.price = price;
    }

    public PriceCalculator() {
    }

    public Integer getStartTime() {
        return startTime;
    }

    public void setStartTime(Integer startTime) {
        this.startTime = startTime;
    }

    public Integer getEndTime() {
        return endTime;
    }

    public void setEndTime(Integer endTime) {
        this.endTime = endTime;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
