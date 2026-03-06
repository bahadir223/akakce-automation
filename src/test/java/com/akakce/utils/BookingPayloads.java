package com.akakce.utils;

public class BookingPayloads {

    public static String createBookingPayload() {
        return "{\n" +
                "  \"firstname\": \"Bahadir\",\n" +
                "  \"lastname\": \"Gunuvar\",\n" +
                "  \"totalprice\": 550,\n" +
                "  \"depositpaid\": true,\n" +
                "  \"bookingdates\": {\n" +
                "    \"checkin\": \"2026-01-01\",\n" +
                "    \"checkout\": \"2026-01-10\"\n" +
                "  },\n" +
                "  \"additionalneeds\": \"Breakfast\"\n" +
                "}";
    }

    public static String updateBookingPayload() {
        return "{\n" +
                "  \"firstname\": \"Leo\",\n" +
                "  \"lastname\": \"Messi\",\n" +
                "  \"totalprice\": 200,\n" +
                "  \"depositpaid\": true,\n" +
                "  \"bookingdates\": {\n" +
                "    \"checkin\": \"2025-02-01\",\n" +
                "    \"checkout\": \"2025-02-10\"\n" +
                "  },\n" +
                "  \"additionalneeds\": \"Lunch\"\n" +
                "}";
    }

    public static String partialUpdatePayload() {
        return "{\n" +
                "  \"firstname\": \"UpdatedName\",\n" +
                "  \"lastname\": \"UpdatedSurname\"\n" +
                "}";
    }

    public static String authPayload() {
        return "{\n" +
                "  \"username\": \"admin\",\n" +
                "  \"password\": \"password123\"\n" +
                "}";
    }
}