package com.yunke.repository.db.dao;
public final class NotificationMessageDao$DefaultImpls {

    public static synthetic int incrementFailCount$default(com.yunke.repository.db.dao.NotificationMessageDao p0, int p1, long p2, int p4, Object p5)
    {
        if (p5 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementFailCount");
        } else {
            if ((p4 & 2) != 0) {
                p2 = System.currentTimeMillis();
            }
            return p0.incrementFailCount(p1, p2);
        }
    }

    public static synthetic int resetFailCount$default(com.yunke.repository.db.dao.NotificationMessageDao p0, int p1, long p2, int p4, Object p5)
    {
        if (p5 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetFailCount");
        } else {
            if ((p4 & 2) != 0) {
                p2 = System.currentTimeMillis();
            }
            return p0.resetFailCount(p1, p2);
        }
    }
}
