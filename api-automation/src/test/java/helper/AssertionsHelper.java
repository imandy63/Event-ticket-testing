package helper;

import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import io.restassured.filter.Filter;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class AssertionsHelper {

    private static final String[] FORBIDDEN_KEYWORDS = {
            // MySQL Leaks
            "Error 1062", "Duplicate entry", "sql: no rows in result set", "Error 1146", "Table",
            // Redis Leaks
            "redis: nil", "connection refused", "OOM command",
            // Go Runtime Leaks
            "panic:", "runtime error", "nil pointer dereference", "invalid memory address",
            // JWT Leaks
            "crypto/rsa", "signature is invalid", "token is expired"
    };

    // Validates that an error response contains all expected core keywords
    public static void verifyErrorKeywords(ValidatableResponse response, String... keywords) {
        for (String keyword : keywords) {
            response.body("message", containsString(keyword));
        }
    }

    public static void verifyNoInternalLeaks(ValidatableResponse response) {
        for (String forbiddenKeyword : FORBIDDEN_KEYWORDS) {
            // Using Hamcrest's 'not(containsString(...))'
            response.body("message", not(containsString(forbiddenKeyword)));
        }
    }

    public static Filter getSecurityScanFilter(){
        return new Filter() {
            @Override
            public Response filter(FilterableRequestSpecification requestSpec,
                                   FilterableResponseSpecification responseSpec,
                                   FilterContext ctx) {

                Response response = ctx.next(requestSpec, responseSpec); // Execute the API Call
                String responseBody = response.getBody().asString();

                // Scan the body for leaks
                for (String forbiddenKeyword : FORBIDDEN_KEYWORDS) {
                    if (responseBody.contains(forbiddenKeyword)) {
                        throw new AssertionError("SECURITY LEAK DETECTED: Response leaked internal stack detail ["
                                + forbiddenKeyword + "]. Full Response: " + responseBody);
                    }
                }
                return response;
            }
        };
    }
}
