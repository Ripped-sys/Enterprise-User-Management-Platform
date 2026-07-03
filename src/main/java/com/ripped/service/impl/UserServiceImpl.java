package com.ripped.service.impl;
import com.baomidou. mybatisplus.core.conditions.query.QueryWrapper;
import com.ripped.dao.UserDao;
import com.ripped.entity.User;
import com.ripped.service.UserService;
import com.ripped.utils.Res;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

@Service
public class UserServiceImpl implements UserService{
    @Resource
    private UserDao userDao;
    @Override
    public Res login(User user){
        User user_mysql =userDao.selectOne(new QueryWrapper<User>().eq("username",user.getUsername()));
        if (user_mysql == null) {
            return new Res(500, "用户名不存在", null);
        }

        return user_mysql.getPassword().equals(user.getPassword())
                ? new Res(200, "Success", null)
                : new Res(500, "Failure", null);
    }

    @Override
    public Res register(User user){
        return userDao.insert(user)>0?new Res(200,"success",null):
        new Res(500,"Failuer",null);
    }
    @Override
    public Res userList(){
        List<User>users=userDao.selectList(null);
        return new Res(200,"success",users);
    }
    @Override
    public Res updUser(User user){
        return userDao.updateById(user)>0?
                new Res(200,"success",null) :
                new Res(500,"failuer",null);
    }
    @Override
    public Res delUser(User user){
        return userDao.deleteById(user)>0?
                new Res(200,"success",null) :
                new Res(500,"failure",null);
    }
}
