package com.zane.mapper;

import com.zane.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    // 手动映射
//    @Results({
//            @Result(column = "creat_time", property = "createTime"),
//            @Result(column = "update_time", property = "updateTime")
//    })

    //@Select("select id, name, create_time As creatTime, update_time As updateTime from dept order by update_time desc")

    /**
     * 查询全部部门数据
     * @return
     */
    @Select("select id, name, create_time, update_time from dept order by update_time desc")
    List<Dept> findAll();

    /**
     * 根据id删除部门
     * @param id
     */
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    /**
     * 添加部门
     * @param dept
     */
    @Insert("insert into dept(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")
    void add(Dept dept);
}
