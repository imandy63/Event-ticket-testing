package utils;

import java.util.Random;

public class Randomize {
        private static final Random RANDOM = new Random();

        public static String caseRandomize(String input) {
            if (input == null) return null;

            StringBuilder result = new StringBuilder();

            for (char c : input.toCharArray()) {
                if (Character.isLetter(c)) {
                    if (RANDOM.nextBoolean()) {
                        result.append(Character.toUpperCase(c));
                    } else {
                        result.append(Character.toLowerCase(c));
                    }
                } else {
                    result.append(c);
                }
            }

            return result.toString();
        }

        
}

