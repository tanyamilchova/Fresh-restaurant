package com.example.restaurant.util;

import java.util.Base64;

public class Base64Validator {

    public static boolean isValidBase64Image(String base64Picture, int maxSizeInBytes) {
        if (base64Picture == null || base64Picture.isBlank()) {
            return false;
        }
        if (!base64Picture.matches("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=)?$")) {
            return false;
        }
        try {
            byte[] decodedBytes = Base64.getDecoder().decode(base64Picture);
            if (decodedBytes.length > maxSizeInBytes) {
                return false;
            }
            String magicNumber = String.format("%02X%02X%02X%02X",
                    decodedBytes[0], decodedBytes[1], decodedBytes[2], decodedBytes[3]);
            if (!magicNumber.startsWith("89504E47") &&
                    !magicNumber.startsWith("FFD8FF")) {
                return false;
            }
        } catch (IllegalArgumentException e) {
            return false;
        }
        return true;
    }
}
