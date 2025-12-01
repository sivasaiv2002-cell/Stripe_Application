package com.example.stripe.dto;

import lombok.Data;
import java.util.List;
import com.example.stripe.pojo.LineItem;   // <-- ADD THIS

@Data
public class LineItemDTO {

    private String successUrl;
    private String cancelUrl;
    private List<LineItem> lineItem;
}
