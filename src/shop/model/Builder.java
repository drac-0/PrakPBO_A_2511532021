package shop.model;
import java.util.ArrayList;
import java.util.List;

public static class Builder {
    private final String orderId; // wajib
    private final Address address; // wajib
    private final List<Line> lines = new ArrayList<>();
    private String note = ""; // pilihan
    private boolean giftWrap = false; // pilihan
    private boolean express = false; // pilihan
    public Builder(String orderId, Address address) {
    this.orderId = orderId;
    this.address = address;
}