package com.yunke.helper.ui.notificationAuto.entity;
public final class NotificationTags {
    public static final int $stable = 0;
    public static final com.yunke.helper.ui.notificationAuto.entity.NotificationTags INSTANCE = None;
    public static final String NOTIFICATION_AUTO_SEND_MSG = "autoSendMessage";
    public static final String NOTIFICATION_SEND_MSG = "sendMsg";
    public static final String NOTIFICATION_WELCOME_SEND_MSG = "notification_welcome_send_msg";

    static NotificationTags()
    {
        com.yunke.helper.ui.notificationAuto.entity.NotificationTags.INSTANCE = new com.yunke.helper.ui.notificationAuto.entity.NotificationTags();
        return;
    }

    private NotificationTags()
    {
        return;
    }
}
