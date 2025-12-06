package com.bid90.wgwui.service;

import com.bid90.wgwui.model.User;
import java.util.List;

public interface UserService {
    User save(User user);

     List<User> listAll();

    void deleteById(Long id);
}
