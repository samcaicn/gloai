package com.yunke.repository.model;
public final class AiAnalysisChatsHistoryBody {
    private String content;
    private int msgId;
    private String role;
    private long sendTime;
    private String type;

    public AiAnalysisChatsHistoryBody()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public AiAnalysisChatsHistoryBody(String p2, String p3, String p4, long p5, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        this.role = p2;
        this.type = p3;
        this.content = p4;
        this.sendTime = p5;
        this.msgId = p7;
        return;
    }

    public synthetic AiAnalysisChatsHistoryBody(String p2, String p3, String p4, long p5, int p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = "1";
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p7 = -1;
        }
        this(p2, p3, p4, p5, p7);
        return;
    }

    public static synthetic com.yunke.repository.model.AiAnalysisChatsHistoryBody copy$default(com.yunke.repository.model.AiAnalysisChatsHistoryBody p0, String p1, String p2, String p3, long p4, int p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.role;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.content;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.sendTime;
        }
        if ((p7 & 16) != 0) {
            p6 = p0.msgId;
        }
        return p0.copy(p1, p2, p3, p4, p6);
    }

    public final String component1()
    {
        return this.role;
    }

    public final String component2()
    {
        return this.type;
    }

    public final String component3()
    {
        return this.content;
    }

    public final long component4()
    {
        return this.sendTime;
    }

    public final int component5()
    {
        return this.msgId;
    }

    public final com.yunke.repository.model.AiAnalysisChatsHistoryBody copy(String p9, String p10, String p11, long p12, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "content");
        return new com.yunke.repository.model.AiAnalysisChatsHistoryBody(p9, p10, p11, p12, p14);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.model.AiAnalysisChatsHistoryBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.repository.model.AiAnalysisChatsHistoryBody) p8).role)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.AiAnalysisChatsHistoryBody) p8).type)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.AiAnalysisChatsHistoryBody) p8).content)) {
                            if (this.sendTime == ((com.yunke.repository.model.AiAnalysisChatsHistoryBody) p8).sendTime) {
                                if (this.msgId == ((com.yunke.repository.model.AiAnalysisChatsHistoryBody) p8).msgId) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final int getMsgId()
    {
        return this.msgId;
    }

    public final String getRole()
    {
        return this.role;
    }

    public final long getSendTime()
    {
        return this.sendTime;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((((this.role.hashCode() * 31) + this.type.hashCode()) * 31) + this.content.hashCode()) * 31) + Long.hashCode(this.sendTime)) * 31) + Integer.hashCode(this.msgId));
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setMsgId(int p1)
    {
        this.msgId = p1;
        return;
    }

    public final void setRole(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.role = p2;
        return;
    }

    public final void setSendTime(long p1)
    {
        this.sendTime = p1;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.role;
        String v1 = this.type;
        String v2 = this.content;
        long v3 = this.sendTime;
        int v5 = this.msgId;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("AiAnalysisChatsHistoryBody(role=");
        v6_1.append(v0_0);
        v6_1.append(", type=");
        v6_1.append(v1);
        v6_1.append(", content=");
        v6_1.append(v2);
        v6_1.append(", sendTime=");
        v6_1.append(v3);
        v6_1.append(", msgId=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
