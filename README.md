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