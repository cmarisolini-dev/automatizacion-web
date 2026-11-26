package org.example.Utils;

import java.util.UUID;

public final class TestData {
    private TestData() {}
    public static final String PASSWORD = "DemoQa2026!";
    public static String uniqueUser(String prefix) {
        return "qa_" + prefix + "_" + UUID.randomUUID().toString().replace("-", "").substring(0, 16);
    }

}
