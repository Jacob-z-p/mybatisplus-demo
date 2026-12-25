# MybatisPlus 快速入门

如何快速使用 `MybatisPlus`？

**第一步，引入 MybatisPlus 的起步依赖。** MybatisPlus 官方提供了 starter，其中集成了 Mybatis 和 MybatisPlus 的所有功能，并且实现了自动装配效果。因此我们可以用 MybatisPlus 的 starter 代替 Mybatis 的 starter：

```xml
<dependency>
    <groupId>com.baomidou</groupId>
    <artifactId>mybatis-plus-boot-starter</artifactId>
    <version>3.5.19</version>
</dependency>
```

**第二步，自定义 Mapper 继承 BaseMapper 接口。**

```java
public interface UserMapper extends BaseMapper<User> {
    
}
```

其中，泛型 `User` 就是对应的表的实体类。

**第三步，调用对应的方法。** 直接调用方法即可。



# MybatisPlus 常见注解

mp 通过扫描实体类，并基于 **反射** 获取实体类信息作为数据库表的信息。

实体类常见约定：（约定大于配置）

- 类名驼峰转下划线作为表名
- 名为 `id` 的字段作为主键
- 变量名驼峰转下划线作为表的字段名

常见注解：

- @TableName
- @TableId：如果没有改配置，那么默认就是 `IdType.ASSIGN_ID`。
- @TableField：
  - 当成员变量名与数据库表字段名不一致时
  - 当成员变量名以is开头且是布尔值时
  -  成员变量名与数据库关键字冲突时（这个要加``符号）
  - 成员变量名不是数据库字段时（这个要加 `exist=false`）

这些注解不用去记，关键就是需要的时候就去查官方文档：[mybatis-plus 常见注解]([注解配置 | MyBatis-Plus](https://baomidou.com/reference/annotation/))



# MybatisPlus 常见配置

常见配置：

```yml
mybatis-plus:
  # 指定mybatis别名包扫描路径,用于给包中的类注册别名
  type-aliases-package: com.jacobzp.mp.domain.po
  # 指定 MyBatis Mapper 对应的 XML 文件位置
  mapper-locations: classpath*:/mapper/**/*.xml
  # 承自 MyBatis 原生支持的配置
  configuration:
    # 下划线转驼峰的映射开关
    map-underscore-to-camel-case: true
    # 二级缓存开关
    cache-enabled: false
  # 全局配置
  global-config:
    # 全局策略下的数据库配置
    db-config:
      # 全局默认主键类型
      id-type: auto
```



# 条件构造器

下图展示条件构造器的继承关系：

![](./img/001-条件构造器继承关系.svg)

- 灰色：抽象类，提供公共功能。
- 蓝色：查询构造器。
- 绿色：更新构造器。
- 箭头：从父类指向子类。



**示例1：查询名字中带'o'的,存款大于等于1000的人的id、username、info、balance字段。**

对应的 SQL 语句：

```mysql
SELECT id, username, info, balance
FROM `user`
WHERE username LIKE '%o%'
  AND balance >= 1000;
```

对应的查询条件构造器为：

```java
QueryWrapper<User> wrapper = new QueryWrapper<User>()
        .select("id", "username", "info", "balance")
        .like("username", "o")
        .ge("balance", 1000);
```

可以看出，如果只是查询，那么只需要一个条件构造器便可以覆盖整个查询 SQL。

```java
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
```





**示例2：更新用于名为 Jack 的用户的余额为2000。**

对应的 SQL 语句：

```mysql
UPDATE `user`
SET balance = 2000
WHERE username = 'Jack';
```

对应的查询条件构造器为：

```java
QueryWrapper<User> wrapper = new QueryWrapper<User>().eq("username", "Jack");
```

那么如何更新呢？直接包装更新条件：

```java
User user = new User();
user.setBalance(2000);
```

可以看出，查询条件构造器只能包装查询条件，对应的更新条件无法处理。

```java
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
```









