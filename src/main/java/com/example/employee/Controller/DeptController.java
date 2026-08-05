package com.example.employee.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class DeptController {

    @Autowired
    private DeptRepository deptRepository=null;

    @GetMapping("test")
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    


}
