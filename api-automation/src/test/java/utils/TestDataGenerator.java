package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class TestDataGenerator {
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static String RandomEmail() {
        return "user_" + UUID.randomUUID() + "@test.com";
    }

    public static String RandomDescription() { return "des_" + UUID.randomUUID(); }

    public static String RandomTicketName() { return "ticket_" + UUID.randomUUID(); }

    public static String RandomEventName() { return "event_" + UUID.randomUUID(); }

    public static String RandomDateTime(int dayDiff) {

        LocalDateTime now = LocalDateTime.now();

        int randomDay =
                ThreadLocalRandom.current()
                        .nextInt(
                                Math.min(0, dayDiff),
                                Math.max(1, dayDiff + 1)
                        );

        int randomHour =
                ThreadLocalRandom.current().nextInt(0, 24);

        int randomMinute =
                ThreadLocalRandom.current().nextInt(0, 60);

        int randomSecond =
                ThreadLocalRandom.current().nextInt(0, 60);

        LocalDateTime randomDate =
                now.plusDays(randomDay)
                        .withHour(randomHour)
                        .withMinute(randomMinute)
                        .withSecond(randomSecond);

        return randomDate.format(DATE_FORMAT);
    }

    public static String GetDateTimeString(int dayDiff, int hourDiff) {

        LocalDateTime now = LocalDateTime.now();

        int randomMinute =
                ThreadLocalRandom.current().nextInt(0, 60);

        int randomSecond =
                ThreadLocalRandom.current().nextInt(0, 60);

        LocalDateTime date =
                now.plusDays(dayDiff)
                        .plusHours(hourDiff)
                        .withMinute(randomMinute)
                        .withSecond(randomSecond);

        return date.format(DATE_FORMAT);
    }

    public static int RandomNumber(int min, int max) {
        return
                ThreadLocalRandom.current()
                        .nextInt(min, max + 1);
    }
}
