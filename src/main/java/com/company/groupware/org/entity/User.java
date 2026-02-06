package com.company.groupware.org.entity;

import com.company.groupware.common.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * 사용자 엔티티.
 * 비밀번호는 BCrypt 해시 후 저장 (SecurityConfig PasswordEncoder).
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 255)
    private String passwordHash;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(length = 20)
    private String employeeNumber;

    @Column(length = 20)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20, columnDefinition = "VARCHAR(20)")
    @Builder.Default
    private UserRole role = UserRole.USER;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20, columnDefinition = "VARCHAR(20)")
    @Builder.Default
    private UserStatus status = UserStatus.ACTIVE;

    @Column(name = "join_date")
    private LocalDate joinDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    @JsonIgnore
    private Department department;

    /** JSON 직렬화용. department.children 접근을 막아 LazyInitializationException 방지 */
    @JsonProperty("department")
    public DepartmentRef getDepartmentRef() {
        if (department == null) return null;
        return new DepartmentRef(department.getId(), department.getName());
    }

    @Getter
    @AllArgsConstructor
    public static class DepartmentRef {
        private final Long id;
        private final String name;
    }

    public enum UserRole {
        ADMIN,
        USER,
        MANAGER
    }

    public enum UserStatus {
        ACTIVE,
        INACTIVE,
        LEAVE
    }
}
