package com.company.groupware.org.controller;

import com.company.groupware.org.dto.DepartmentTreeDto;
import com.company.groupware.org.entity.Department;
import com.company.groupware.org.entity.User;
import com.company.groupware.org.service.OrgService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 조직도 API.
 */
@RestController
@RequestMapping("/api/org")
@RequiredArgsConstructor
public class OrgController {

    private final OrgService orgService;

    @GetMapping("/departments")
    public ResponseEntity<List<DepartmentTreeDto>> getTopLevelDepartments() {
        return ResponseEntity.ok(orgService.findTopLevelDepartments());
    }

    @GetMapping("/departments/{id}")
    public ResponseEntity<Department> getDepartment(@PathVariable Long id) {
        return ResponseEntity.ok(orgService.getDepartmentById(id));
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getUsers() {
        return ResponseEntity.ok(orgService.findAllUsers());
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(orgService.getUserById(id));
    }
}
