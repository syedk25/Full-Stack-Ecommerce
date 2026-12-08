package com.ecommerce.backend.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.convert.Jsr310Converters.LocalDateTimeToInstantConverter;

import com.ecommerce.backend.domain.OrderStatus;
import com.ecommerce.backend.domain.PaymentStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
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
public class Order {
  @Id
 @GeneratedValue(strategy = GenerationType.AUTO)
 private Long id;

 private String orderId;

 @ManyToOne 
 private User user;

 private Long sellerId;

 @OneToMany (mappedBy = "order",cascade = CascadeType.ALL,orphanRemoval = true)
 private List<OrderItem> orderItems=new ArrayList<>();

 @ManyToOne 
 private Address shippingAddress;

 @Embedded 
 private PaymentDetails paymentDetails=new PaymentDetails();

 private double totalMrpPrice;

 private Integer totalSellingPrice;

 private Integer discount;

 private OrderStatus orderStatus;

 private int totalItem;

 private PaymentStatus paymentStatus=PaymentStatus.PENDING;

 private LocalDateTime orderDate=LocalDateTime.now();
 private LocalDateTime deliverDate = orderDate.plusDays(7);
 // here we set deliver date for any order 7 days
}
