package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.entity.*;
import com.klu.service.CourseManager;

@RestController
//http://localhost:8087/courses
@RequestMapping("/courses")
@ResponseBody
public class CourseController 
{
    @Autowired
    CourseManager cm;

    // Insert
    //http://localhost:8087/courses/insert
    @PostMapping("/insert")
    public String insert(@RequestBody Course c1)
    {
        return cm.insertData(c1);
    }

    // Get All
    //http://localhost:8087/courses/getall
    @GetMapping("/getall")
    public List<Course> getAll()
    {
        return cm.getAllData();
    }

    // Get By Id
    //http://localhost:8087/courses/getbyid/1
    @GetMapping("/getbyid/{id}")
    public Course getById(@PathVariable Long id)
    {
        return cm.getDataById(id);
    }

    // Update
    //http://localhost:8087/courses/update/1
    @PutMapping("/update/{id}")
    public String update(@PathVariable Long id, @RequestBody Course c2)
    {
        return cm.updateAllData(id, c2);
    }

    // Delete
    //http://localhost:8087/courses/delete/1
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id)
    {
        return cm.deleteData(id);
    }

    // Search
    //http://localhost:8087/courses/search/java
    @GetMapping("/search/{title}")
    public List<Course> search(@PathVariable String title)
    {
        return cm.searchByTitle(title);
    }
}