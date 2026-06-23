package utils;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonUtils {

    private static final ObjectMapper mapper =
            new ObjectMapper();

    public static String toJson(Object object) {
        try {
            return mapper.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(object);
        } catch (Exception e) {
            return String.valueOf(object);
        }
    }
}