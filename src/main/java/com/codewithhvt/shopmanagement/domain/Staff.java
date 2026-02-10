package com.codewithhvt.shopmanagement.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "staff")
public class Staff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "staff_id")
    private Long staffId;

    @Column(name = "staff_code")
    @NotNull(message = "Staff code cannot be null")
    private String staffCode;

    @Column(name = "staff_name")
    @NotNull(message = "Staff name cannot be null")
    private String staffName;

    @Column(name="tel")
    @NotNull(message = "Telephone number cannot be null")
    private String tel;

    @Column(name = "address")
    @NotNull(message = "Address cannot be null")
    private String address;

    @ManyToOne
    @JoinColumn(name = "shop_id", nullable = false)
    private Shop shop;

    @Column(name ="id_no")
    @NotNull(message = "ID number cannot be null")
    private String idNo;

    @Column(name="status")
    @NotNull(message = "Status cannot be null")
    private String status;

    @OneToMany(mappedBy = "createdUser", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Help> helps;

}
