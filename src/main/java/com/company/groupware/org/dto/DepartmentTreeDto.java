package com.company.groupware.org.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/** 조직도 트리 직렬화용 DTO. 엔티티의 Lazy 컬렉션을 건드리지 않음 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepartmentTreeDto {

    private Long id;
    private String name;
    private String code;
    private String description;
    private Integer sortOrder;
    private Instant createdAt;
    private Instant updatedAt;

    @Builder.Default
    private List<DepartmentTreeDto> children = new ArrayList<>();
}
