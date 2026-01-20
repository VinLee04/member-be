package com.demo.app.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Lỗi không xác định", HttpStatus.BAD_REQUEST.value()),
    UNAUTHENTICATED(1001, "Chưa xác thực", HttpStatus.BAD_REQUEST.value()),
    UNAUTHORIZED(1002, "Tài khoảng không đủ quyền hạn", HttpStatus.BAD_REQUEST.value()),
    INVALID_KEY(1003, "Dữ liệu nhập không đúng định dạng", HttpStatus.BAD_REQUEST.value()),
    RESPONSE_EXCEPTION(1005, "Lỗi không xác định khi trả dữ liệu về", HttpStatus.BAD_REQUEST.value()),

    EMAIL_EXISTED(2006, "Email đã tồn tại", HttpStatus.BAD_REQUEST.value()),
    EMAIL_NOT_FOUND(2007, "Email không tồn tại", HttpStatus.BAD_REQUEST.value()),
    USER_NOT_FOUND(2008, "Tài khoảng không tồn tại", HttpStatus.BAD_REQUEST.value()),
    USER_IS_ENABLED(2009, "Tài khoảng đã được kích hoạt trước đó", HttpStatus.BAD_REQUEST.value()),
    VERIFY_CODE_ID_NOT_MATCHED(2020, "Mã xác minh không khớp", HttpStatus.BAD_REQUEST.value()),
    USER_WAS_DELETED(2011, "Tài khoảng đã bị xóa", HttpStatus.BAD_REQUEST.value()),
    USER_WAS_NOT_VERIFIED(2012, "Tài khoảng chưa đươc kích hoạt", HttpStatus.BAD_REQUEST.value()),
    USER_WAS_ACTIVATED(2013, "Tài khoảng đang hoạt động", HttpStatus.BAD_REQUEST.value()),
    USER_WAS_BLOCKED(2014, "Tài khoảng đã bị chặn", HttpStatus.BAD_REQUEST.value()),
    PASSWORD_IS_NOT_MATCHED(2015, "Mật khẩu không đúng", HttpStatus.BAD_REQUEST.value()),
    REFRESH_TOKEN_EXPIRED(2017, "The refresh token has expired.", HttpStatus.BAD_REQUEST.value()),

    ROLE_NOT_FOUND(3001, "Role ID does not exist", HttpStatus.BAD_REQUEST.value()),
    ROLE_NAME_NOT_EXIST(3001, "Role name does not exist", HttpStatus.BAD_REQUEST.value()),

    UPLOAD_IMAGE_FAILED(1016, "Upload hình ảnh thất bại", HttpStatus.BAD_REQUEST.value()),
    FILE_EMPTY(1004, "File không được rỗng", HttpStatus.BAD_REQUEST.value()),

    PROGRAMMING_TOOL_NAME_EXISTED(1018, "The name of the programming tool must not be duplicated.", HttpStatus.BAD_REQUEST.value()),

    APP_TOOL_NOT_FOUND(7001, "App tool id does not exist", HttpStatus.BAD_REQUEST.value()),
    APP_TOOL_NAME_EXISTED(7002, "The name of the app tool must not be duplicated.", HttpStatus.BAD_REQUEST.value()),

    DEPARTMENT_NOT_FOUND(8001, "Department id does not exist", HttpStatus.BAD_REQUEST.value()),
    USER_IN_DEPARTMENT_ALREADY(8001, "The user is already in the department.", HttpStatus.BAD_REQUEST.value()),
    ;

    private final int code;
    private final String message;
    private final int httpStatus;
    public String formatMessage(Object... args) {
        return String.format(this.message, args);
    }
}