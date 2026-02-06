package com.company.groupware.org.service;

import com.company.groupware.common.exception.ResourceNotFoundException;
import com.company.groupware.org.dto.DepartmentTreeDto;
import com.company.groupware.org.entity.Department;
import com.company.groupware.org.entity.User;
import com.company.groupware.org.repository.DepartmentRepository;
import com.company.groupware.org.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 조직도(부서·사용자) 서비스.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrgService {

    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;

    /** 부서 전체를 로드한 뒤 DTO 트리로 변환해 반환 (엔티티 Lazy 컬렉션 미사용) */
    public List<DepartmentTreeDto> findTopLevelDepartments() {
        List<Department> all = departmentRepository.findAllWithParentOrderBySortOrderAsc();
        Map<Long, DepartmentTreeDto> dtoById = all.stream()
                .collect(Collectors.toMap(Department::getId, this::toDto));
        for (Department d : all) {
            if (d.getParent() != null) {
                DepartmentTreeDto parentDto = dtoById.get(d.getParent().getId());
                if (parentDto != null) {
                    parentDto.getChildren().add(dtoById.get(d.getId()));
                }
            }
        }
        return all.stream()
                .filter(d -> d.getParent() == null)
                .sorted(Comparator.comparing(Department::getSortOrder, Comparator.nullsLast(Comparator.naturalOrder())))
                .map(d -> dtoById.get(d.getId()))
                .collect(Collectors.toList());
    }

    private DepartmentTreeDto toDto(Department d) {
        return DepartmentTreeDto.builder()
                .id(d.getId())
                .name(d.getName())
                .code(d.getCode())
                .description(d.getDescription())
                .sortOrder(d.getSortOrder())
                .createdAt(d.getCreatedAt())
                .updatedAt(d.getUpdatedAt())
                .children(new ArrayList<>())
                .build();
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department", id));
    }

    public List<User> findAllUsers() {
        return userRepository.findAllWithDepartment();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id));
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("사용자를 찾을 수 없습니다. email=" + email));
    }
}
