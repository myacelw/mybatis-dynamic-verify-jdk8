package com.example.demo.model;

import io.github.myacelw.mybatis.dynamic.core.annotation.BasicField;
import io.github.myacelw.mybatis.dynamic.core.annotation.IdField;
import io.github.myacelw.mybatis.dynamic.core.annotation.Model;
import io.github.myacelw.mybatis.dynamic.core.annotation.ToMany;

import java.util.List;

@Model(comment = "部门表")
public class Department {

    @IdField
    private Integer id;

    @BasicField(ddlComment = "部门名称")
    private String name;
    
    @BasicField(ddlComment = "是否启用")
    private Boolean active;

    @ToMany
    private List<User> users;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public List<User> getUsers() { return users; }
    public void setUsers(List<User> users) { this.users = users; }
    
    public static final class Fields {
        public static final String id = "id";
        public static final String name = "name";
        public static final String active = "active";
        public static final String users = "users";
    }
}