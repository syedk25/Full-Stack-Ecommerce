package com.ecommerce.backend.model;

import lombok.Data;

/**
 * BankDetails
 */
@Data
public class BankDetails {
 private String accountNumber;
 private String accountHolderName;
 // private String bankName;
 private String ifscCode;
}
