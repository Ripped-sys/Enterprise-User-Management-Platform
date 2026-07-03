package com.ripped.service;

import com.ripped.entity.User;
import com.ripped.utils.Res;
public interface    UserService {
    Res login(User user);
    Res register(User user);
    Res userList();
    Res updUser(User user);
    Res delUser(User user);
}
