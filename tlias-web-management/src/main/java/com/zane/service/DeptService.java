package com.zane.service;

import com.zane.pojo.Dept;

import java.util.List;

public interface DeptService {
    /**
     * 查询全部部门数据
     * @return
     */
    List<Dept> findAll();
    /**
     * 根据id删除部门
     * @param id
     */
    void deleteById(Integer id);
    /**
     * 添加部门
     * @param dept
     */
    void add(Dept dept);
}
