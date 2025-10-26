package util;

import com.cloudinary.Cloudinary;

import java.util.HashMap;
import java.util.Map;

public class CloudinaryFactory {

    private static Cloudinary cloudinary;

    private CloudinaryFactory() {}

    public static Cloudinary getInstance() {
        if (cloudinary == null) {
            Map<String, String> config = new HashMap<>();
            config.put("cloud_name", System.getenv("CLOUD_NAME"));
            config.put("api_key", System.getenv("API_KEY"));
            config.put("api_secret", System.getenv("API_SECRET"));
            cloudinary = new Cloudinary(config);
        }
        return cloudinary;
    }
}
