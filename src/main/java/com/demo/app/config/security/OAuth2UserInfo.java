package com.demo.app.config.security;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OAuth2UserInfo {
    private String id;
    private String name;
    private String email;
    private String imageUrl;
    private String provider;

    public static OAuth2UserInfo extractFromGoogle(Map<String, Object> attributes) {
        return OAuth2UserInfo.builder()
                .id((String) attributes.get("sub"))
                .name((String) attributes.get("name"))
                .email((String) attributes.get("email"))
                .imageUrl((String) attributes.get("picture"))
                .provider("GOOGLE")
                .build();
    }

    public static OAuth2UserInfo extractFromFacebook(Map<String, Object> attributes) {
        String imageUrl = null;
        if (attributes.containsKey("picture") && attributes.get("picture") instanceof Map) {
            Map<String, Object> pictureData = (Map<String, Object>) ((Map<String, Object>) attributes.get("picture")).get("data");
            if (pictureData.containsKey("url")) {
                imageUrl = (String) pictureData.get("url");
            }
        }

        return OAuth2UserInfo.builder()
                .id((String) attributes.get("id"))
                .name((String) attributes.get("name"))
                .email((String) attributes.get("email"))
                .imageUrl(imageUrl)
                .provider("FACEBOOK")
                .build();
    }
}