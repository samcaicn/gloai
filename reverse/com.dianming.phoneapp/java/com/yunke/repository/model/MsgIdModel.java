package com.yunke.repository.model;
public final class MsgIdModel {
    private String msgId;

    public MsgIdModel()
    {
        this(0, 1, 0);
        return;
    }

    public MsgIdModel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msgId");
        this.msgId = p2;
        return;
    }

    public synthetic MsgIdModel(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.repository.model.MsgIdModel copy$default(com.yunke.repository.model.MsgIdModel p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.msgId;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.msgId;
    }

    public final com.yunke.repository.model.MsgIdModel copy(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msgId");
        return new com.yunke.repository.model.MsgIdModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.model.MsgIdModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgId, ((com.yunke.repository.model.MsgIdModel) p4).msgId)) {
                    return 1;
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

    public final String getMsgId()
    {
        return this.msgId;
    }

    public int hashCode()
    {
        return this.msgId.hashCode();
    }

    public final void setMsgId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgId = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.msgId;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("MsgIdModel(msgId=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
