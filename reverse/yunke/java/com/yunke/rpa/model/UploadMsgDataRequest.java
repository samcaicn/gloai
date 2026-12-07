package com.yunke.rpa.model;
public final class UploadMsgDataRequest {
    private final String liveTaskId;
    private final String loginWechatId;
    private final java.util.List pcWechatMessageList;
    private final String sourceType;

    public UploadMsgDataRequest(String p2, String p3, String p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "pcWechatMessageList");
        this.loginWechatId = p2;
        this.liveTaskId = p3;
        this.sourceType = p4;
        this.pcWechatMessageList = p5;
        return;
    }

    public static synthetic com.yunke.rpa.model.UploadMsgDataRequest copy$default(com.yunke.rpa.model.UploadMsgDataRequest p0, String p1, String p2, String p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.loginWechatId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.liveTaskId;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.sourceType;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.pcWechatMessageList;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.loginWechatId;
    }

    public final String component2()
    {
        return this.liveTaskId;
    }

    public final String component3()
    {
        return this.sourceType;
    }

    public final java.util.List component4()
    {
        return this.pcWechatMessageList;
    }

    public final com.yunke.rpa.model.UploadMsgDataRequest copy(String p1, String p2, String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pcWechatMessageList");
        com.yunke.rpa.model.UploadMsgDataRequest v0_2 = new com.yunke.rpa.model.UploadMsgDataRequest;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.UploadMsgDataRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.loginWechatId, ((com.yunke.rpa.model.UploadMsgDataRequest) p5).loginWechatId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveTaskId, ((com.yunke.rpa.model.UploadMsgDataRequest) p5).liveTaskId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.sourceType, ((com.yunke.rpa.model.UploadMsgDataRequest) p5).sourceType)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.pcWechatMessageList, ((com.yunke.rpa.model.UploadMsgDataRequest) p5).pcWechatMessageList)) {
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
            return 1;
        }
    }

    public final String getLiveTaskId()
    {
        return this.liveTaskId;
    }

    public final String getLoginWechatId()
    {
        return this.loginWechatId;
    }

    public final java.util.List getPcWechatMessageList()
    {
        return this.pcWechatMessageList;
    }

    public final String getSourceType()
    {
        return this.sourceType;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.loginWechatId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v0_1 = b.a.a((v0_4 * 31), this.liveTaskId, 31);
        String v3_0 = this.sourceType;
        if (v3_0 != null) {
            v1 = v3_0.hashCode();
        }
        return (this.pcWechatMessageList.hashCode() + ((v0_1 + v1) * 31));
    }

    public String toString()
    {
        String v0_0 = this.loginWechatId;
        String v1 = this.liveTaskId;
        String v2 = this.sourceType;
        String v5_3 = this.pcWechatMessageList;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("UploadMsgDataRequest(loginWechatId=");
        v3_1.append(v0_0);
        v3_1.append(", liveTaskId=");
        v3_1.append(v1);
        v3_1.append(", sourceType=");
        v3_1.append(v2);
        v3_1.append(", pcWechatMessageList=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
