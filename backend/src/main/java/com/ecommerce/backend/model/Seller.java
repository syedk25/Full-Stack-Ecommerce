package com.ecommerce.backend.model;
 
import com.ecommerce.backend.domain.AccountStatus;
import com.ecommerce.backend.domain.USER_ROLE;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Seller
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Entity
public class Seller {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String sellerName;
 private String mobile;

 @Column(unique=true,nullable=false)
 private String email;
 private String password;

 @Embedded 
 private BusinessDetails businessDetails=new BusinessDetails();

 @Embedded 
 private BankDetails bankDetails=new BankDetails();

 @OneToMany (cascade = CascadeType.ALL)
 private Address pickupAddress=new Address();

 private String GSTIN;
 private USER_ROLE role=USER_ROLE.ROLE_SELLER;
 private boolean isEmailVerified=false;
 private AccountStatus accountStatus=AccountStatus.PENDING_VERIFICATION;
 
}
