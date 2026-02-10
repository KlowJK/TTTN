package com.codewithhvt.shopmanagement.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.extern.apachecommons.CommonsLog;

@Entity
@Table(name = "help")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Help {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "help_id")
    private Long helpId;

    @Column(name = "help_name")
    @NotNull(message = "Help name cannot be null")
    private String helpName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_help_id")
    private Help parentHelpId;

    @Column(name = "type")
    @NotNull(message = "Help type cannot be null")
    private String type;

    @Column(name = "position")
    @NotNull(message = "Help position cannot be null")
    private String position;

    @Column(name = "content")
    @NotNull(message = "Help content cannot be null")
    private String content;

    @Column(name = "status")
    @NotNull(message = "Help status cannot be null")
    private String status;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "created_user")
    private Staff createdUser;
}
