package com.bid90.wgwui.dto;

import com.bid90.wgwui.model.UserRole;
import lombok.Data;

@Data
public class UserFormData {
    private String name;
    private String email;
    private String password;
    private UserRole role;

}
