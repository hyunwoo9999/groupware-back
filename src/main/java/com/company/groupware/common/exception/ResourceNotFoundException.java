package com.company.groupware.common.exception;

/**
 * 리소스를 찾을 수 없을 때 사용.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resource, Object id) {
        super(resource + "를 찾을 수 없습니다. id=" + id);
    }
}
