package com.jacobzp.mp.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.jacobzp.mp.domain.po.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@SpringBootTest
class UserMapperTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    void testInsert() {
        User user = new User();
//        user.setId(5L);
        user.setUsername("jacob-z-p");
        user.setPassword("123456789");
        user.setPhone("18688990022");
        user.setBalance(20000);
        user.setInfo("{\"age\": 23, \"intro\": \"数学老师\", \"gender\": \"male\"}");
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        userMapper.insert(user);
    }

    @Test
    void testSelectById() {
        User user = userMapper.selectById(5L);
        System.out.println("user = " + user);
    }


    @Test
    void testQueryByIds() {
        List<User> users = userMapper.selectByIds(List.of(1L, 2L, 3L, 4L));
        users.forEach(System.out::println);
    }

    @Test
    void testUpdateById() {
        User user = new User();
        user.setId(5L);
        user.setBalance(20000);
        userMapper.updateById(user);
    }

    @Test
    void testDeleteUser() {
        userMapper.deleteById(5L);
    }

    @Test
    void testQueryWrapper() {
        /*
         * 查询名字中带'o'的,存款大于等于1000的人的id、username、info、balance字段
         */
        // 1.构造查询条件
        QueryWrapper<User> wrapper = new QueryWrapper<User>()
                .select("id", "username", "info", "balance")
                .like("username", "o")
                .ge("balance", 1000);

        // 2.查询
        List<Map<String, Object>> users = userMapper.selectMaps(wrapper);
        users.forEach(System.out::println);
    }

    @Test
    void testUpdateByQueryWrapper() {
        /*
         * 更新用于名为 Jack 的用户的余额为2000
         */
        // 1.要更新的数据
        User user = new User();
        user.setBalance(2000);

        // 2.要更新的条件
        QueryWrapper<User> wrapper = new QueryWrapper<User>().eq("username", "Jack");

        // 3.更新
        userMapper.update(user, wrapper);
    }

}