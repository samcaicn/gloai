package com.yunke.module_api.bean;
public final class ARTCAICallBean implements java.io.Serializable {
    private final String aiAgentId;
    private final String aiAgentUserId;
    private final String channelId;
    private final String instanceId;
    private final String requestId;
    private final String token;
    private final String userId;

    public ARTCAICallBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        this.aiAgentId = p1;
        this.instanceId = p2;
        this.channelId = p3;
        this.aiAgentUserId = p4;
        this.userId = p5;
        this.requestId = p6;
        this.token = p7;
        return;
    }

    public static synthetic com.yunke.module_api.bean.ARTCAICallBean copy$default(com.yunke.module_api.bean.ARTCAICallBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.aiAgentId;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.instanceId;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.channelId;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.aiAgentUserId;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.userId;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.requestId;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.token;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.aiAgentId;
    }

    public final String component2()
    {
        return this.instanceId;
    }

    public final String component3()
    {
        return this.channelId;
    }

    public final String component4()
    {
        return this.aiAgentUserId;
    }

    public final String component5()
    {
        return this.userId;
    }

    public final String component6()
    {
        return this.requestId;
    }

    public final String component7()
    {
        return this.token;
    }

    public final com.yunke.module_api.bean.ARTCAICallBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        return new com.yunke.module_api.bean.ARTCAICallBean(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.ARTCAICallBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiAgentId, ((com.yunke.module_api.bean.ARTCAICallBean) p5).aiAgentId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.instanceId, ((com.yunke.module_api.bean.ARTCAICallBean) p5).instanceId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.channelId, ((com.yunke.module_api.bean.ARTCAICallBean) p5).channelId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiAgentUserId, ((com.yunke.module_api.bean.ARTCAICallBean) p5).aiAgentUserId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.ARTCAICallBean) p5).userId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.requestId, ((com.yunke.module_api.bean.ARTCAICallBean) p5).requestId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.module_api.bean.ARTCAICallBean) p5).token)) {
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

    public final String getInstanceId()
    {
        return this.instanceId;
    }

    public final String getRequestId()
    {
        return this.requestId;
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
        int v0_13 = (v0_9 * 31);
        int v2_9 = this.instanceId;
        if (v2_9 != 0) {
            v2_0 = v2_9.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_13 + v2_0) * 31);
        int v2_1 = this.channelId;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.aiAgentUserId;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.userId;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.requestId;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_11 = ((v0_8 + v2_8) * 31);
        String v3_1 = this.token;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_11 + v1);
    }

    public String toString()
    {
        String v2_1 = this.channelId;
        String v3 = this.aiAgentUserId;
        String v4 = this.userId;
        String v5 = this.requestId;
        String v9_2 = this.token;
        StringBuilder v0_1 = qq0.m("ARTCAICallBean(aiAgentId=", this.aiAgentId, ", instanceId=", this.instanceId, ", channelId=");
        qq0.x(v0_1, v2_1, ", aiAgentUserId=", v3, ", userId=");
        qq0.x(v0_1, v4, ", requestId=", v5, ", token=");
        return ee.k(v0_1, v9_2, ")");
    }
}
