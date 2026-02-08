package com.example.demo.model;

import io.github.myacelw.mybatis.dynamic.core.annotation.BasicField;
import io.github.myacelw.mybatis.dynamic.core.annotation.IdField;
import io.github.myacelw.mybatis.dynamic.core.annotation.Model;
import io.github.myacelw.mybatis.dynamic.core.annotation.ToOne;
import io.github.myacelw.mybatis.dynamic.core.annotation.IgnoreField;
import io.github.myacelw.mybatis.dynamic.core.ext.ExtBean;

import java.util.HashMap;
import java.util.Map;

@Model(comment = "用户表")
public class User implements ExtBean {

    @IdField
    private Integer id;

    @BasicField(ddlComment = "用户名", ddlNotNull = true)
    private String name;

    @BasicField(ddlComment = "年龄")
    private Integer age;
    
    @BasicField(ddlComment = "状态")
    private Integer status;
    
    @BasicField(ddlComment = "是否VIP")
    private Boolean vip;

    @BasicField(ddlComment = "部门ID")
    private Integer departmentId;

    @ToOne
    private Department department;
    
    @IgnoreField
    private Map<String, Object> ext = new HashMap<>();

    @Override
    public Map<String, Object> getExt() {
        return ext;
    }

    public void setExt(Map<String, Object> ext) {
        this.ext = ext;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Boolean getVip() { return vip; }
    public void setVip(Boolean vip) { this.vip = vip; }

    public Integer getDepartmentId() { return departmentId; }
    public void setDepartmentId(Integer departmentId) { this.departmentId = departmentId; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public static final class Fields {
        public static final String id = "id";
        public static final String name = "name";
        public static final String age = "age";
        public static final String status = "status";
        public static final String vip = "vip";
        public static final String departmentId = "departmentId";
        public static final String department = "department";
    }
}