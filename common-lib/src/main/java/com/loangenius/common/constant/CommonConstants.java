package com.loangenius.common.constant;

public final class CommonConstants {
    private CommonConstants() {
        // utility class
    }

    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String BEARER_TOKEN_PREFIX = "Bearer ";
    public static final String KAFKA_LOAN_TOPIC = "loan-events";
    public static final String KAFKA_NOTIFICATION_TOPIC = "notification-events";
    public static final String SOLR_LOAN_COLLECTION = "loans";
}
