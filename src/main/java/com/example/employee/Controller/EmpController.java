package com.example.employee.Controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee.Entity.EmpEntity;
import com.example.employee.repository.EmpRepository;

@RestController
public class EmpController {

    @Autowired
    private EmpRepository empRepository=null;

private static final Logger log=LoggerFactory.getLogger(EmpController.class);


    @GetMapping("test")
    public String getMethodName() {
        log.info("xxxxxxxxINfoxxxxxxxx");
        log.debug("xxxxxxxxDebugxxxxxxxx");
        log.warn("xxxxxxxxWarnxxxxxxxx");
        log.error("xxxxxxxxErrorxxxxxxxx");

        return "Hello Pranjali here";
    }


    @GetMapping("/employees")
    public List<EmpEntity> getEmployee() {
        return empRepository.findAll();
    }


    @GetMapping("/employees/{id}")
    public Optional<EmpEntity> getEmpById(@PathVariable("id") Integer id) {
        return empRepository.findById(id);
    }

    @PostMapping("/employees")
    public EmpEntity AddEmp(@RequestBody EmpEntity emp){
        return empRepository.save(emp);
    }

    @PutMapping("/employees")
    public EmpEntity updateEmp(@RequestBody EmpEntity emp){
        return empRepository.save(emp);
    }
    @PutMapping("employees/{id}")
    public String UpdateEmpById(@PathVariable("id")Integer id,@RequestBody EmpEntity emp){
    Optional<EmpEntity>tempEmp=empRepository.findById(id);
    if(tempEmp.isPresent())
    {
        empRepository.save(emp);
        return "User"+id+"Data Updated.....";
    }
    else
    {
        empRepository.save(emp);
        return "User"+id+"was not exist.so new user created";
    }
    }

    @PatchMapping("/employees/{id}")
public String patchEmployee(@PathVariable("id") Integer empid,
                            @RequestBody EmpEntity emp) {

    Optional<EmpEntity> optionalEmployee = empRepository.findById(empid);

    if (optionalEmployee.isPresent()) {

        EmpEntity entry = optionalEmployee.get();

        entry.setEmpid(empid);
        entry.setName(emp.getName());

        empRepository.save(entry);

        return "Employee updated successfully";
    }

    return "Employee not found";
}


/*@PatchMapping("/employees/{id}")
public String patchEmployee(@PathVariable("id") Integer empid,
                            @RequestBody Map<String, Object> objectMap) {

    Optional<EmpEntity> optionalEmployee = empRepository.findById(empid);

    if (optionalEmployee.isPresent()) {

        EmpEntity entry = optionalEmployee.get();

        objectMap.forEach((key, value) -> {

            Field field = ReflectionUtils.findField(EmpEntity.class, key);

            if (field != null) {
                field.setAccessible(true);
                ReflectionUtils.setField(field, entry, value);
            }
        });

        empRepository.save(entry);

        return "Employee updated successfully";
    }

    return "Employee not found";
}*/
}




