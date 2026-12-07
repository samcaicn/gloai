package com.yunke.module_api.bean;
public final class BaiRongRoomBean {
    private boolean allowUseToken;
    private boolean isSingle;
    private String requestId;
    private String taskSubId;
    private final String token;
    private final String wsUrl;

    public BaiRongRoomBean(String p1, String p2, String p3, boolean p4, String p5, boolean p6)
    {
        p1.getClass();
        p2.getClass();
        this.token = p1;
        this.wsUrl = p2;
        this.requestId = p3;
        this.allowUseToken = p4;
        this.taskSubId = p5;
        this.isSingle = p6;
        return;
    }

    public synthetic BaiRongRoomBean(String p8, String p9, String p10, boolean p11, String p12, boolean p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 8) != 0) {
            p11 = 1;
        }
        if ((p14 & 32) != 0) {
            p13 = 0;
        }
        this(p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.module_api.bean.BaiRongRoomBean copy$default(com.yunke.module_api.bean.BaiRongRoomBean p0, String p1, String p2, String p3, boolean p4, String p5, boolean p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.token;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.wsUrl;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.requestId;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.allowUseToken;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.taskSubId;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.isSingle;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.token;
    }

    public final String component2()
    {
        return this.wsUrl;
    }

    public final String component3()
    {
        return this.requestId;
    }

    public final boolean component4()
    {
        return this.allowUseToken;
    }

    public final String component5()
    {
        return this.taskSubId;
    }

    public final boolean component6()
    {
        return this.isSingle;
    }

    public final com.yunke.module_api.bean.BaiRongRoomBean copy(String p1, String p2, String p3, boolean p4, String p5, boolean p6)
    {
        p1.getClass();
        p2.getClass();
        return new com.yunke.module_api.bean.BaiRongRoomBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.BaiRongRoomBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.module_api.bean.BaiRongRoomBean) p5).token)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.wsUrl, ((com.yunke.module_api.bean.BaiRongRoomBean) p5).wsUrl)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.requestId, ((com.yunke.module_api.bean.BaiRongRoomBean) p5).requestId)) {
                            if (this.allowUseToken == ((com.yunke.module_api.bean.BaiRongRoomBean) p5).allowUseToken) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskSubId, ((com.yunke.module_api.bean.BaiRongRoomBean) p5).taskSubId)) {
                                    if (this.isSingle == ((com.yunke.module_api.bean.BaiRongRoomBean) p5).isSingle) {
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
            return 1;
        }
    }

    public final boolean getAllowUseToken()
    {
        return this.allowUseToken;
    }

    public final String getRequestId()
    {
        return this.requestId;
    }

    public final String getTaskSubId()
    {
        return this.taskSubId;
    }

    public final String getToken()
    {
        return this.token;
    }

    public final String getWsUrl()
    {
        return this.wsUrl;
    }

    public int hashCode()
    {
        String v2_0;
        int v0_8 = ax3.b((this.token.hashCode() * 31), 31, this.wsUrl);
        String v2_4 = this.requestId;
        int v3 = 0;
        if (v2_4 != null) {
            v2_0 = v2_4.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_3 = qq0.c(((v0_8 + v2_0) * 31), 31, this.allowUseToken);
        String v2_2 = this.taskSubId;
        if (v2_2 != null) {
            v3 = v2_2.hashCode();
        }
        return (Boolean.hashCode(this.isSingle) + ((v0_3 + v3) * 31));
    }

    public final boolean isSingle()
    {
        return this.isSingle;
    }

    public final void saveUseRequestId()
    {
        this.requestId = 0;
        return;
    }

    public final void saveUseToken()
    {
        this.allowUseToken = 0;
        return;
    }

    public final void setAllowUseToken(boolean p1)
    {
        this.allowUseToken = p1;
        return;
    }

    public final void setRequestId(String p1)
    {
        this.requestId = p1;
        return;
    }

    public final void setSingle(boolean p1)
    {
        this.isSingle = p1;
        return;
    }

    public final void setTaskSubId(String p1)
    {
        this.taskSubId = p1;
        return;
    }

    public String toString()
    {
        String v2 = this.requestId;
        boolean v3 = this.allowUseToken;
        String v4 = this.taskSubId;
        String v8_3 = this.isSingle;
        StringBuilder v0_1 = qq0.m("BaiRongRoomBean(token=", this.token, ", wsUrl=", this.wsUrl, ", requestId=");
        qq0.y(v0_1, v2, ", allowUseToken=", v3, ", taskSubId=");
        v0_1.append(v4);
        v0_1.append(", isSingle=");
        v0_1.append(v8_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
