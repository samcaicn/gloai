package com.yunke.lib_call.postcall.retry;
public final class AddWechatRetryPayload extends uk1 {
    private final String actionId;
    private final String addWechatErrorMsg;
    private final int addWechatStatus;
    private final String baiRongRequestId;
    private final boolean isBaiRongSingle;
    private final com.yunke.lib_call.postcall.ReportStep step;
    private final String taskSubId;

    public AddWechatRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, String p4, boolean p5, int p6, String p7)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        this.step = p1;
        this.taskSubId = p2;
        this.actionId = p3;
        this.baiRongRequestId = p4;
        this.isBaiRongSingle = p5;
        this.addWechatStatus = p6;
        this.addWechatErrorMsg = p7;
        return;
    }

    public synthetic AddWechatRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, String p4, boolean p5, int p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p1 = com.yunke.lib_call.postcall.ReportStep.ADD_WECHAT;
        }
        if ((p8 & 32) != 0) {
            p6 = 1;
        }
        if ((p8 & 64) != 0) {
            p7 = 0;
        }
        this(p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.retry.AddWechatRetryPayload copy$default(com.yunke.lib_call.postcall.retry.AddWechatRetryPayload p0, com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, String p4, boolean p5, int p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.step;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.taskSubId;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.actionId;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.baiRongRequestId;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.isBaiRongSingle;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.addWechatStatus;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.addWechatErrorMsg;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final com.yunke.lib_call.postcall.ReportStep component1()
    {
        return this.step;
    }

    public final String component2()
    {
        return this.taskSubId;
    }

    public final String component3()
    {
        return this.actionId;
    }

    public final String component4()
    {
        return this.baiRongRequestId;
    }

    public final boolean component5()
    {
        return this.isBaiRongSingle;
    }

    public final int component6()
    {
        return this.addWechatStatus;
    }

    public final String component7()
    {
        return this.addWechatErrorMsg;
    }

    public final com.yunke.lib_call.postcall.retry.AddWechatRetryPayload copy(com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, String p4, boolean p5, int p6, String p7)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        return new com.yunke.lib_call.postcall.retry.AddWechatRetryPayload(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.postcall.retry.AddWechatRetryPayload)) {
                if (this.step == ((com.yunke.lib_call.postcall.retry.AddWechatRetryPayload) p5).step) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskSubId, ((com.yunke.lib_call.postcall.retry.AddWechatRetryPayload) p5).taskSubId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.actionId, ((com.yunke.lib_call.postcall.retry.AddWechatRetryPayload) p5).actionId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.baiRongRequestId, ((com.yunke.lib_call.postcall.retry.AddWechatRetryPayload) p5).baiRongRequestId)) {
                                if (this.isBaiRongSingle == ((com.yunke.lib_call.postcall.retry.AddWechatRetryPayload) p5).isBaiRongSingle) {
                                    if (this.addWechatStatus == ((com.yunke.lib_call.postcall.retry.AddWechatRetryPayload) p5).addWechatStatus) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.addWechatErrorMsg, ((com.yunke.lib_call.postcall.retry.AddWechatRetryPayload) p5).addWechatErrorMsg)) {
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

    public final String getActionId()
    {
        return this.actionId;
    }

    public final String getAddWechatErrorMsg()
    {
        return this.addWechatErrorMsg;
    }

    public final int getAddWechatStatus()
    {
        return this.addWechatStatus;
    }

    public final String getBaiRongRequestId()
    {
        return this.baiRongRequestId;
    }

    public com.yunke.lib_call.postcall.ReportStep getStep()
    {
        return this.step;
    }

    public final String getTaskSubId()
    {
        return this.taskSubId;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_1 = ax3.b(ax3.b((this.step.hashCode() * 31), 31, this.taskSubId), 31, this.actionId);
        int v2_0 = this.baiRongRequestId;
        int v3 = 0;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v0_6 = s12.c(this.addWechatStatus, qq0.c(((v0_1 + v2_1) * 31), 31, this.isBaiRongSingle), 31);
        String v4_1 = this.addWechatErrorMsg;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_6 + v3);
    }

    public final boolean isBaiRongSingle()
    {
        return this.isBaiRongSingle;
    }

    public String toString()
    {
        String v0_0 = this.step;
        String v1_0 = this.taskSubId;
        String v2 = this.actionId;
        String v3 = this.baiRongRequestId;
        boolean v4 = this.isBaiRongSingle;
        int v5 = this.addWechatStatus;
        String v8_2 = this.addWechatErrorMsg;
        StringBuilder v6_1 = new StringBuilder("AddWechatRetryPayload(step=");
        v6_1.append(v0_0);
        v6_1.append(", taskSubId=");
        v6_1.append(v1_0);
        v6_1.append(", actionId=");
        qq0.x(v6_1, v2, ", baiRongRequestId=", v3, ", isBaiRongSingle=");
        v6_1.append(v4);
        v6_1.append(", addWechatStatus=");
        v6_1.append(v5);
        v6_1.append(", addWechatErrorMsg=");
        return ee.k(v6_1, v8_2, ")");
    }
}
