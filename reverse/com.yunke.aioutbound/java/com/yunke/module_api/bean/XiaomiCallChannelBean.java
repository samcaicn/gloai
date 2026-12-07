package com.yunke.module_api.bean;
public final class XiaomiCallChannelBean implements java.io.Serializable {
    private final String aiAgentId;
    private final String aiAgentUserId;
    private final String channelId;
    private final String expirationTime;
    private final String instanceId;
    private final String requestId;
    private final String serverUrl;
    private final String sessionId;
    private final String token;
    private final String userId;

    public XiaomiCallChannelBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public XiaomiCallChannelBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        this.aiAgentId = p1;
        this.instanceId = p2;
        this.aiAgentUserId = p3;
        this.userId = p4;
        this.requestId = p5;
        this.token = p6;
        this.channelId = p7;
        this.sessionId = p8;
        this.serverUrl = p9;
        this.expirationTime = p10;
        return;
    }

    public synthetic XiaomiCallChannelBean(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p2 = 0;
        }
        if ((p12 & 2) != 0) {
            p3 = 0;
        }
        if ((p12 & 4) != 0) {
            p4 = 0;
        }
        if ((p12 & 8) != 0) {
            p5 = 0;
        }
        if ((p12 & 16) != 0) {
            p6 = 0;
        }
        if ((p12 & 32) != 0) {
            p7 = 0;
        }
        if ((p12 & 64) != 0) {
            p8 = 0;
        }
        if ((p12 & 128) != 0) {
            p9 = 0;
        }
        if ((p12 & 256) != 0) {
            p10 = 0;
        }
        if ((p12 & 512) != 0) {
            p11 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.module_api.bean.XiaomiCallChannelBean copy$default(com.yunke.module_api.bean.XiaomiCallChannelBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.aiAgentId;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.instanceId;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.aiAgentUserId;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.userId;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.requestId;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.token;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.channelId;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.sessionId;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.serverUrl;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.expirationTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final String component1()
    {
        return this.aiAgentId;
    }

    public final String component10()
    {
        return this.expirationTime;
    }

    public final String component2()
    {
        return this.instanceId;
    }

    public final String component3()
    {
        return this.aiAgentUserId;
    }

    public final String component4()
    {
        return this.userId;
    }

    public final String component5()
    {
        return this.requestId;
    }

    public final String component6()
    {
        return this.token;
    }

    public final String component7()
    {
        return this.channelId;
    }

    public final String component8()
    {
        return this.sessionId;
    }

    public final String component9()
    {
        return this.serverUrl;
    }

    public final com.yunke.module_api.bean.XiaomiCallChannelBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        return new com.yunke.module_api.bean.XiaomiCallChannelBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.XiaomiCallChannelBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiAgentId, ((com.yunke.module_api.bean.XiaomiCallChannelBean) p5).aiAgentId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.instanceId, ((com.yunke.module_api.bean.XiaomiCallChannelBean) p5).instanceId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiAgentUserId, ((com.yunke.module_api.bean.XiaomiCallChannelBean) p5).aiAgentUserId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.XiaomiCallChannelBean) p5).userId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.requestId, ((com.yunke.module_api.bean.XiaomiCallChannelBean) p5).requestId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.module_api.bean.XiaomiCallChannelBean) p5).token)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.channelId, ((com.yunke.module_api.bean.XiaomiCallChannelBean) p5).channelId)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sessionId, ((com.yunke.module_api.bean.XiaomiCallChannelBean) p5).sessionId)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.serverUrl, ((com.yunke.module_api.bean.XiaomiCallChannelBean) p5).serverUrl)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.expirationTime, ((com.yunke.module_api.bean.XiaomiCallChannelBean) p5).expirationTime)) {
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

    public final String getAiAgentId()
    {
        return this.aiAgentId;
    }

    public final String getAiAgentUserId()
    {
        return this.aiAgentUserId;
    }

    public final String getChannelId()
    {
        return this.channelId;
    }

    public final String getExpirationTime()
    {
        return this.expirationTime;
    }

    public final String getInstanceId()
    {
        return this.instanceId;
    }

    public final String getRequestId()
    {
        return this.requestId;
    }

    public final String getServerUrl()
    {
        return this.serverUrl;
    }

    public final String getSessionId()
    {
        return this.sessionId;
    }

    public final String getToken()
    {
        return this.token;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.aiAgentId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_15 = this.instanceId;
        if (v2_15 != 0) {
            v2_0 = v2_15.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.aiAgentUserId;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.userId;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.requestId;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.token;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.channelId;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.sessionId;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.serverUrl;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v0_18 = ((v0_15 + v2_14) * 31);
        String v3_1 = this.expirationTime;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_18 + v1);
    }

    public String toString()
    {
        String v2_1 = this.aiAgentUserId;
        String v3 = this.userId;
        String v4 = this.requestId;
        String v5 = this.token;
        String v6 = this.channelId;
        String v7 = this.sessionId;
        String v8 = this.serverUrl;
        String v12_2 = this.expirationTime;
        StringBuilder v0_1 = qq0.m("XiaomiCallChannelBean(aiAgentId=", this.aiAgentId, ", instanceId=", this.instanceId, ", aiAgentUserId=");
        qq0.x(v0_1, v2_1, ", userId=", v3, ", requestId=");
        qq0.x(v0_1, v4, ", token=", v5, ", channelId=");
        qq0.x(v0_1, v6, ", sessionId=", v7, ", serverUrl=");
        return s12.l(v0_1, v8, ", expirationTime=", v12_2, ")");
    }
}
