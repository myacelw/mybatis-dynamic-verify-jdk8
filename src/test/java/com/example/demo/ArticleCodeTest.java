package com.example.demo;

import com.example.demo.model.Department;
import com.example.demo.model.User;
import io.github.myacelw.mybatis.dynamic.core.metadata.query.condition.Condition;
import io.github.myacelw.mybatis.dynamic.core.metadata.query.Join;
import io.github.myacelw.mybatis.dynamic.core.metadata.Model;
import io.github.myacelw.mybatis.dynamic.core.metadata.field.Field;
import io.github.myacelw.mybatis.dynamic.spring.service.BaseService;
import io.github.myacelw.mybatis.dynamic.core.service.ModelService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ArticleCodeTest {

    @Autowired
    private BaseService<Integer, User> userService;
    
    @Autowired
    private BaseService<Integer, Department> departmentService;
    
    @Autowired
    private ModelService modelService;

    @Test
    void testBasicCrud() {
        User user = new User();
        user.setName("John");
        user.setAge(25);
        
        // Test Insert
        Integer id = userService.insert(user);
        assertNotNull(id);
        
        // Test Query
        List<User> list = userService.query()
                .where(c -> c.gt(User.Fields.age, 18))
                .exec();
        assertFalse(list.isEmpty());
        assertEquals("John", list.get(0).getName());
    }
    
    @Test
    void testFluentQuery() {
        User user = new User();
        user.setName("Fluent");
        user.setAge(20);
        user.setStatus(1);
        user.setVip(true);
        userService.insert(user);
        
        List<User> list = userService.query()
                .where(c -> c.eq(User.Fields.status, 1)
                        .and(sub -> sub.gt(User.Fields.age, 18)
                                .or()
                                .eq(User.Fields.vip, true)))
                .exec();
        
        assertFalse(list.isEmpty());
    }
    
    @Test
    void testRelationships() {
        Department dept = new Department();
        dept.setName("IT");
        dept.setActive(true);
        Integer deptId = departmentService.insert(dept);
        
        User user = new User();
        user.setName("Alice");
        user.setDepartment(dept); 
        user.setDepartmentId(deptId); 
        userService.insert(user);
        
        // v0.1.1 New Join Syntax
        List<User> list2 = userService.query()
                .joins(Join.inner("department").on(c -> c.eq("active", true)))
                .where(c -> c.eq(User.Fields.name, "Alice"))
                .exec();
        assertFalse(list2.isEmpty());
    }
}