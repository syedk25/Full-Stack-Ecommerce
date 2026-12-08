package com.ecommerce.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * BusinessDetails
 */
@Data 
@AllArgsConstructor @NoArgsConstructor 
public class BusinessDetails {
 private String businessName;
 private String businessEmail;
 private String businessMobile;
 private String businessAddress;
 private String logo;
 private String banner;
}
 