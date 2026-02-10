package com.codewithhvt.shopmanagement.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "shop")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Shop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shop_id")
    private Long shopId;

    @Column(name = "shop_code")
    @NotNull(message = "Shop code cannot be null")
    private String shopCode;

    @Column(name = "shop_name")
    @NotNull(message = "Shop name cannot be null")
    private String shopName;

    @Column(name = "tel")
    @NotNull(message = "Telephone number cannot be null")
    private String tel;

    @Column(name = "address")
    @NotNull(message = "Address cannot be null")
    private String address;

    @Column(name = "shop_path")
    @NotNull(message = "Shop path cannot be null")
    private String shopPath;

    @Column(name = "status")
    @NotNull(message = "Status cannot be null")
    private String status;

    @Column(name ="created_date")
    @NotNull(message = "Created date cannot be null")
    private Date createdDate;

    @OneToMany(mappedBy = "shop", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Staff> staffs;
}
