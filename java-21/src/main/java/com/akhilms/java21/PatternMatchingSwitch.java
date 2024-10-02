package com.akhilms.java21;

/**
 * Java 21 - Pattern Matching for switch (JEP 441, finalised)
 * Key feature: Match on type AND deconstruct in one step. Works with sealed types.
 */
public class PatternMatchingSwitch {

    sealed interface Notification permits EmailNotification, SmsNotification, PushNotification {}
    record EmailNotification(String to, String subject, String body) implements Notification {}
    record SmsNotification(String phoneNumber, String message) implements Notification {}
    record PushNotification(String deviceToken, String title, boolean urgent) implements Notification {}

    // Pattern matching switch — type check + cast + deconstruct in one expression
    static String formatNotification(Notification n) {
        return switch (n) {
            case EmailNotification e    -> "Email to " + e.to() + ": [" + e.subject() + "] " + e.body();
            case SmsNotification s      -> "SMS to " + s.phoneNumber() + ": " + s.message();
            case PushNotification p when p.urgent() -> "URGENT PUSH to " + p.deviceToken() + ": " + p.title();
            case PushNotification p     -> "Push to " + p.deviceToken() + ": " + p.title();
        };
    }

    // Guarded patterns with 'when'
    static String classifyNumber(Object obj) {
        return switch (obj) {
            case Integer i when i < 0   -> "negative integer: " + i;
            case Integer i when i == 0  -> "zero";
            case Integer i              -> "positive integer: " + i;
            case Double d               -> "double: " + d;
            case String s when s.isBlank() -> "blank string";
            case String s               -> "string: " + s;
            case null                   -> "null value";
            default                     -> "unknown: " + obj;
        };
    }

    public static void main(String[] args) {
        System.out.println(formatNotification(new EmailNotification("akhil@sap.com", "Meeting", "See you at 10am")));
        System.out.println(formatNotification(new SmsNotification("+919876543210", "OTP: 123456")));
        System.out.println(formatNotification(new PushNotification("token-abc", "Server Down!", true)));
        System.out.println(formatNotification(new PushNotification("token-xyz", "New message", false)));

        System.out.println(classifyNumber(-5));
        System.out.println(classifyNumber(0));
        System.out.println(classifyNumber(42));
        System.out.println(classifyNumber(3.14));
        System.out.println(classifyNumber("hello"));
        System.out.println(classifyNumber(null));
    }
}
