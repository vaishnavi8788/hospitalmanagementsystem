package com.hospital.util;
public class MailUtil {
    public static void send(String to, String subject, String body) {
        System.out.println("[Simulated Email] To:"+to+" Subject:"+subject+"\n"+body);
    }
}
