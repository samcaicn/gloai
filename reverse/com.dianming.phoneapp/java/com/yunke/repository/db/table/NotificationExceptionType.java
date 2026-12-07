package com.yunke.repository.db.table;
public final class NotificationExceptionType {
    public static final int FRIEND_VERIFICATION = 1;
    public static final com.yunke.repository.db.table.NotificationExceptionType INSTANCE = None;
    public static final int NORMAL = 0;
    public static final int RECALL_MESSAGE = 3;
    public static final int RED_PACKET = 4;
    public static final int SYSTEM_NOTIFICATION = 2;

    static NotificationExceptionType()
    {
        com.yunke.repository.db.table.NotificationExceptionType.INSTANCE = new com.yunke.repository.db.table.NotificationExceptionType();
        return;
    }

    private NotificationExceptionType()
    {
        return;
    }

    public final String getDescription(int p3)
    {
        if (p3 == null) {
            return "正常消息";
        } else {
            if (p3 == 1) {
                return "好友验证消息";
            } else {
                if (p3 == 2) {
                    return "系统通知消息";
                } else {
                    if (p3 == 3) {
                        return "撤回消息";
                    } else {
                        if (p3 == 4) {
                            return "红包消息";
                        } else {
                            StringBuilder v0_3 = new StringBuilder();
                            v0_3.append("未知类型(");
                            v0_3.append(p3);
                            v0_3.append(")");
                            return v0_3.toString();
                        }
                    }
                }
            }
        }
    }

    public final boolean isException(int p1)
    {
        if (p1 <= 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean needSpecialHandling(int p3)
    {
        if ((p3 == 1) || (p3 == 2)) {
            return 1;
        } else {
            return 0;
        }
    }
}
