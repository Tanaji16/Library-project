package com.readradar.library_api.model;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {
    private Long userId;
    private String fullName;
    private String emailId;
    private String pincode;
    private List<CartItem> cart;
}