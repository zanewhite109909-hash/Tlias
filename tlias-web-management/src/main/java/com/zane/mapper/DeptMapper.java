package com.zane.mapper;

import com.zane.pojo.Dept;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DeptMapper {
    // 手动映射
//    @Results({
//            @Result(column = "creat_time", property = "createTime"),
//            @Result(column = "update_time", property = "updateTime")
//    })

    //@Select("select id, name, create_time As creatTime, update_time As updateTime from dept order by update_time desc")
    @Select("select id, name, create_time, update_time from dept order by update_time desc")
    List<Dept> findAll();
}
