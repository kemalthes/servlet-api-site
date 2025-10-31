package util;

import com.cloudinary.Cloudinary;

import java.util.HashMap;
import java.util.Map;

public class CloudinaryFactory {

    private static Cloudinary cloudinary;

    private CloudinaryFactory() {}

    public static Cloudinary getInstance(String cloudName, String apiKey, String apiSecret) {
        if (cloudinary == null) {
            Map<String, String> config = new HashMap<>();
            config.put("cloud_name", cloudName);
            config.put("api_key", apiKey);
            config.put("api_secret", apiSecret);
            cloudinary = new Cloudinary(config);
        }
        return cloudinary;
    }
}
