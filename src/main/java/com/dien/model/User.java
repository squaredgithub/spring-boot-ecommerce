package com.dien.model;

import com.dien.domain.USER_ROLE;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)

    private String password;
    private String fullName;
    private String email;
    private String mobile;
    private USER_ROLE role= USER_ROLE.ROLE_CUSTOMER;
    private Set<Address> addresses =new HashSet<>();
    private Set<Coupon> usedCoupons=new HashSet<>();
}
