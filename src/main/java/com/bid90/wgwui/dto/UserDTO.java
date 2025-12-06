package com.bid90.wgwui.dto;

import com.bid90.wgwui.model.User;
import com.bid90.wgwui.model.UserRole;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;


@Data
@NoArgsConstructor
public class UserDTO {

    private Long id;
    private String name;
    private String email;
    private UserRole role;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public UserDTO(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.role = user.getRole();

        this.createTime = user.getCreateTime();
        this.updateTime = user.getUpdateTime();
    }

}
