package com.zane.controller;

import com.zane.pojo.Dept;
import com.zane.pojo.Result;
import com.zane.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DeptController {
    @Autowired
    private DeptService deptService;

    //    @RequestMapping(value = "/depts", method = RequestMethod.GET)
    @GetMapping("/depts")
    public Result list() {
        System.out.println("查询全部部门数据");
        List<Dept> list = deptService.findAll();
        return Result.success(list);
    }

    /**
     * 删除部门-方式1：使用HttpServletRequest
     * @param request
     * @return
     */
//    @DeleteMapping("/depts")
//    public Result delete(HttpServletRequest request) {
//        String idStr = request.getParameter("id");
//        int id = Integer.parseInt(idStr);
//        System.out.println("删除部门数据" + id);
//        return Result.success();
//    }

    /**
     * 删除部门-方式2：使用@RequestParam
     *注意事项：一旦声明了@RequestParam注解，该参数在请求时必须传递，否则会报错（required默认值为true）
     * @param deptId
     * @return
     */
//    @DeleteMapping("/depts")
//    public Result delete(@RequestParam(value = "id", required = false) Integer deptId) {
//        System.out.println("删除部门数据" + deptId);
//        return Result.success();
//    }

    /**
     * 删除部门-方式3：省略@RequestParam（前端传参与服务器方法参数名一致）
     * @param id
     * @return
     */
    @DeleteMapping("/depts")
    public Result delete(Integer id) {
        System.out.println("删除部门数据" + id);
        deptService.deleteById(id);
        return Result.success();
    }
    /**
     * 添加部门
     *
     */
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept) {
        System.out.println("添加部门数据" + dept);
        deptService.add(dept);
        return Result.success();
    }
}
