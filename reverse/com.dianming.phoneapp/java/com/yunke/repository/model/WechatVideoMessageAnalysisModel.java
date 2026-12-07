package com.yunke.repository.model;
public final class WechatVideoMessageAnalysisModel {
    private String batchId;
    private java.util.List chats;
    private String msgId;
    private String subType;
    private Integer type;

    public WechatVideoMessageAnalysisModel()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public WechatVideoMessageAnalysisModel(Integer p2, String p3, String p4, String p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "chats");
        this.type = p2;
        this.subType = p3;
        this.batchId = p4;
        this.msgId = p5;
        this.chats = p6;
        return;
    }

    public synthetic WechatVideoMessageAnalysisModel(Integer p2, String p3, String p4, String p5, java.util.List p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = new java.util.ArrayList();
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.repository.model.WechatVideoMessageAnalysisModel copy$default(com.yunke.repository.model.WechatVideoMessageAnalysisModel p0, Integer p1, String p2, String p3, String p4, java.util.List p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.subType;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.batchId;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.msgId;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.chats;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final Integer component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.subType;
    }

    public final String component3()
    {
        return this.batchId;
    }

    public final String component4()
    {
        return this.msgId;
    }

    public final java.util.List component5()
    {
        return this.chats;
    }

    public final com.yunke.repository.model.WechatVideoMessageAnalysisModel copy(Integer p8, String p9, String p10, String p11, java.util.List p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "chats");
        return new com.yunke.repository.model.WechatVideoMessageAnalysisModel(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WechatVideoMessageAnalysisModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.WechatVideoMessageAnalysisModel) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.subType, ((com.yunke.repository.model.WechatVideoMessageAnalysisModel) p5).subType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.batchId, ((com.yunke.repository.model.WechatVideoMessageAnalysisModel) p5).batchId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgId, ((com.yunke.repository.model.WechatVideoMessageAnalysisModel) p5).msgId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.chats, ((com.yunke.repository.model.WechatVideoMessageAnalysisModel) p5).chats)) {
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

    public final String getBatchId()
    {
        return this.batchId;
    }

    public final java.util.List getChats()
    {
        return this.chats;
    }

    public final String getMsgId()
    {
        return this.msgId;
    }

    public final String getSubType()
    {
        return this.subType;
    }

    public final Integer getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.type;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        String v2_0;
        int v0_9 = (v0_8 * 31);
        String v2_4 = this.subType;
        if (v2_4 != null) {
            v2_0 = v2_4.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        String v2_1 = this.batchId;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.msgId;
        if (v2_3 != null) {
            v1_0 = v2_3.hashCode();
        }
        return (((v0_4 + v1_0) * 31) + this.chats.hashCode());
    }

    public final void setBatchId(String p1)
    {
        this.batchId = p1;
        return;
    }

    public final void setChats(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.chats = p2;
        return;
    }

    public final void setMsgId(String p1)
    {
        this.msgId = p1;
        return;
    }

    public final void setSubType(String p1)
    {
        this.subType = p1;
        return;
    }

    public final void setType(Integer p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.type;
        String v1 = this.subType;
        String v2 = this.batchId;
        String v3 = this.msgId;
        java.util.List v4 = this.chats;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("WechatVideoMessageAnalysisModel(type=");
        v5_1.append(v0_0);
        v5_1.append(", subType=");
        v5_1.append(v1);
        v5_1.append(", batchId=");
        v5_1.append(v2);
        v5_1.append(", msgId=");
        v5_1.append(v3);
        v5_1.append(", chats=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
