package com.progresssoft.Bloomberg.dto;

import lombok.Data;

@Data
public class DealDto {

    private String dealId;         
    private String fromCurrency;   
    private String toCurrency;     
    private String dealTimestamp; 
    private String amount; 
    
   
}
