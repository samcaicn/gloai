package com.yunke.module_db.bean;
public final class YunkePushExecutedMsgRecord {
    private final long executedAt;
    private final String msgId;
    private final String userId;

    public YunkePushExecutedMsgRecord(String p1, String p2, long p3)
    {
        p1.getClass();
        p2.getClass();
        this.userId = p1;
        this.msgId = p2;
        this.executedAt = p3;
        return;
    }

    public static synthetic com.yunke.module_db.bean.YunkePushExecutedMsgRecord copy$default(com.yunke.module_db.bean.YunkePushExecutedMsgRecord p0, String p1, String p2, long p3, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.userId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.msgId;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.executedAt;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.userId;
    }

    public final String component2()
    {
        return this.msgId;
    }

    public final long component3()
    {
        return this.executedAt;
    }

    public final com.yunke.module_db.bean.YunkePushExecutedMsgRecord copy(String p1, String p2, long p3)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_db.bean.YunkePushExecutedMsgRecord;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.module_db.bean.YunkePushExecutedMsgRecord)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_db.bean.YunkePushExecutedMsgRecord) p6).userId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgId, ((com.yunke.module_db.bean.YunkePushExecutedMsgRecord) p6).msgId)) {
                        if (this.executedAt == ((com.yunke.module_db.bean.YunkePushExecutedMsgRecord) p6).executedAt) {
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final long getExecutedAt()
    {
        return this.executedAt;
    }

    public final String getMsgId()
    {
        return this.msgId;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.executedAt) + ax3.b((this.userId.hashCode() * 31), 31, this.msgId));
    }

    public String toString()
    {
        return ax3.q(qq0.m("YunkePushExecutedMsgRecord(userId=", this.userId, ", msgId=", this.msgId, ", executedAt="), this.executedAt, ")");
    }
}
