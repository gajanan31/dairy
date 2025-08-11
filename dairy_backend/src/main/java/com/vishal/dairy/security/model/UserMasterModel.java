package com.vishal.dairy.security.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="user_master")
public class UserMasterModel {

    @Id
    @Column(name="user_id")
    private Integer userId;
    @Column(name="username")
    private String username;
    @Column(name="password")
    private String password;
    @Column(name="role_id")
    private Integer roleId;
    @Column(name="dairy_id")
    private Integer dairyId;
    @Column(name="employee_id")
    private Integer employeeId;
}
