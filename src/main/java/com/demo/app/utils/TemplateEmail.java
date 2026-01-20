package com.demo.app.utils;

public class TemplateEmail {
    public static final String SUBJECT_REGISTER = "Kích hoạt tài khoản";
    public static final String SUBJECT_RESET = "Khôi phục mật khẩu";
    public static final String EMAIL_TEMPLATE_REGISTER ="<div style=\"font-size: 16px; letter-spacing: normal;\">Chào" +
            " [[name]]," +
            "</div><div style=\"font-size: 16px; letter-spacing: normal;\"><i><br></i></div>" +
            "<div style=\"font-size: 16px; letter-spacing: normal;\">" +
            "Cảm ơn bạn đã đăng ký tài khoản. Để hoàn tất quá trình đăng ký, vui lòng sử dụng mã xác minh sau:" +
            "</div>" +
            "<div style=\"font-size: 16px; letter-spacing: normal;\"><i><br></i></div>" +
            "<div style=\"font-size: 24px; font-weight: bold; color: #0066cc; text-align: center; padding: 10px;\">" +
            "<strong>[[VERIFY_CODE]]</strong></div>" +
            "<div style=\"font-size: 16px; letter-spacing: normal;\"><br></div>" +
            "<div style=\"font-size: 16px; letter-spacing: normal;\">" +
            "Mã xác minh này có hiệu lực trong 24 giờ. Nếu bạn không thực hiện yêu cầu này, vui lòng bỏ qua email này." +
            "</div>" +
            "<div style=\"font-size: 16px; letter-spacing: normal;\"><br></div>" +
            "<div style=\"font-size: 16px; letter-spacing: normal;\">Trân trọng,<br>Đội ngũ Vin Lee</div>";

    public static final String CONTENT_RESET = "<p>Xin chào [[name]],</p>" +
            "<p>Bạn có một lời đề nghị khôi phục lại mật khẩu.</p>" +
            "<p><a href=\"[[VERIFY_CODE]]\" target=\"_blank\">Đổi mật khẩu</a></p>" +
            "<br>";
}
