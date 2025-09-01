package com.service.bestride.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Document("rapidofares")
public class RapidoFares {

    @Id
    @Field("_id")
    private String id;

    private String city;

    private String zone;

    @Field("pincode_start")
    private Integer pincodeStart;

    @Field("pindode_end")
    private Integer pincodeEnd;

    @Field("price_calculator")
    private List<PriceCalculator> priceCalculator;

    private String code;

    public RapidoFares() {
    }

    public RapidoFares(String id, String city, String zone, Integer pincodeStart, Integer pincodeEnd, List<PriceCalculator> priceCalculator, String code) {
        this.id = id;
        this.city = city;
        this.zone = zone;
        this.pincodeStart = pincodeStart;
        this.pincodeEnd = pincodeEnd;
        this.priceCalculator = priceCalculator;
        this.code = code;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public Integer getPincodeStart() {
        return pincodeStart;
    }

    public void setPincodeStart(Integer pincodeStart) {
        this.pincodeStart = pincodeStart;
    }

    public Integer getPincodeEnd() {
        return pincodeEnd;
    }

    public void setPincodeEnd(Integer pincodeEnd) {
        this.pincodeEnd = pincodeEnd;
    }

    public List<PriceCalculator> getPriceCalculator() {
        return priceCalculator;
    }

    public void setPriceCalculator(List<PriceCalculator> priceCalculator) {
        this.priceCalculator = priceCalculator;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
