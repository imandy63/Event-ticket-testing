package core;

public class Account {
    private static final String adminEmail = "admin@gmail.com";
    private static final String adminPassword = "admin@123";

    private static final String staticUserEmail = "test@gmail.com";
    private static final String staticUserPassword = "Abc@1234";

    public static String getAdminEmail(){
        return adminEmail;
    }

    public static String getAdminPassword(){
        return adminPassword;
    }

    public static String getStaticUserEmail(){
        return staticUserEmail;
    }

    public static String getStaticUserPassword(){
        return staticUserPassword;
    }
}
