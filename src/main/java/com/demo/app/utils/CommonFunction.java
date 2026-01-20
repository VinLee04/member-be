package com.demo.app.utils;

import com.demo.app.dto.common.CustomMultipartFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Component
public class CommonFunction {

    private static final Logger log = LoggerFactory.getLogger(CommonFunction.class);

    public static MultipartFile convertUrlToMultipartFile(String imageUrl, String fileName) throws IOException {
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<byte[]> response = restTemplate.getForEntity(imageUrl, byte[].class);

        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            byte[] imageBytes = response.getBody();
            log.info("Downloaded image from URL: {} (Size: {} bytes)", imageUrl, imageBytes.length);
            return new CustomMultipartFile(imageBytes, fileName, "image/jpeg");
        }

        throw new IOException("Failed to download image from URL: " + imageUrl);
    }

}
