package com.demo.app.dto.response.user;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserLanguageRes {
    int id;
    String language;
    String level;
    String description;
}
