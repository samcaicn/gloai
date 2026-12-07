package com.yunke.repository.model;
public final class AiAnalysisHistoryBody {
    private final java.util.List chats;
    private final String subType;
    private final int type;

    public AiAnalysisHistoryBody(int p2, String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "subType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "chats");
        this.type = p2;
        this.subType = p3;
        this.chats = p4;
        return;
    }

    public synthetic AiAnalysisHistoryBody(int p1, String p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.AiAnalysisHistoryBody copy$default(com.yunke.repository.model.AiAnalysisHistoryBody p0, int p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.subType;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.chats;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.subType;
    }

    public final java.util.List component3()
    {
        return this.chats;
    }

    public final com.yunke.repository.model.AiAnalysisHistoryBody copy(int p2, String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "subType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "chats");
        return new com.yunke.repository.model.AiAnalysisHistoryBody(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AiAnalysisHistoryBody)) {
                if (this.type == ((com.yunke.repository.model.AiAnalysisHistoryBody) p5).type) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.subType, ((com.yunke.repository.model.AiAnalysisHistoryBody) p5).subType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.chats, ((com.yunke.repository.model.AiAnalysisHistoryBody) p5).chats)) {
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

    public final java.util.List getChats()
    {
        return this.chats;
    }

    public final String getSubType()
    {
        return this.subType;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.type) * 31) + this.subType.hashCode()) * 31) + this.chats.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.type;
        String v1 = this.subType;
        java.util.List v2 = this.chats;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("AiAnalysisHistoryBody(type=");
        v3_1.append(v0_0);
        v3_1.append(", subType=");
        v3_1.append(v1);
        v3_1.append(", chats=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
