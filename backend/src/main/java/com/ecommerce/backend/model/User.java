package com.ecommerce.backend.model;
 
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.ManyToAny;

import com.ecommerce.backend.domain.USER_ROLE;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
 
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

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Entity
public class User {
 @Id @GeneratedValue(strategy =GenerationType.AUTO)
 private Long id;

 private String email;
 private String name;
 private String mobile;
 
 @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
 private String password;

 private USER_ROLE role = USER_ROLE.ROLE_CUSTOMER;

 @OneToMany 
 private Set<Address> addressess=new HashSet<>();

 @ManyToAny 
 @JsonIgnore // to avoid sending the usedCoupons in the response
 private Set<Coupon> usedCoupons=new HashSet<>();

}
