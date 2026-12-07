package com.yunke.lib_call.postcall.retry;
public final class PostMessageRetryPayload extends uk1 {
    private final String actionId;
    private final String baiRongRequestId;
    private final boolean isBaiRongSingle;
    private final String smsContent;
    private final com.yunke.lib_call.postcall.ReportStep step;
    private final String taskSubId;

    public PostMessageRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, String p4, String p5, boolean p6)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        this.step = p1;
        this.taskSubId = p2;
        this.actionId = p3;
        this.smsContent = p4;
        this.baiRongRequestId = p5;
        this.isBaiRongSingle = p6;
        return;
    }

    public synthetic PostMessageRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, String p4, String p5, boolean p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p1 = com.yunke.lib_call.postcall.ReportStep.POST_MESSAGE;
        }
        this(p1, p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.retry.PostMessageRetryPayload copy$default(com.yunke.lib_call.postcall.retry.PostMessageRetryPayload p0, com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, String p4, String p5, boolean p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.step;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.taskSubId;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.actionId;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.smsContent;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.baiRongRequestId;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.isBaiRongSingle;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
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
        return this.smsContent;
    }

    public final String component5()
    {
        return this.baiRongRequestId;
    }

    public final boolean component6()
    {
        return this.isBaiRongSingle;
    }

    public final com.yunke.lib_call.postcall.retry.PostMessageRetryPayload copy(com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, String p4, String p5, boolean p6)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        return new com.yunke.lib_call.postcall.retry.PostMessageRetryPayload(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.postcall.retry.PostMessageRetryPayload)) {
                if (this.step == ((com.yunke.lib_call.postcall.retry.PostMessageRetryPayload) p5).step) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskSubId, ((com.yunke.lib_call.postcall.retry.PostMessageRetryPayload) p5).taskSubId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.actionId, ((com.yunke.lib_call.postcall.retry.PostMessageRetryPayload) p5).actionId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.smsContent, ((com.yunke.lib_call.postcall.retry.PostMessageRetryPayload) p5).smsContent)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.baiRongRequestId, ((com.yunke.lib_call.postcall.retry.PostMessageRetryPayload) p5).baiRongRequestId)) {
                                    if (this.isBaiRongSingle == ((com.yunke.lib_call.postcall.retry.PostMessageRetryPayload) p5).isBaiRongSingle) {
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

    public final String getActionId()
    {
        return this.actionId;
    }

    public final String getBaiRongRequestId()
    {
        return this.baiRongRequestId;
    }

    public final String getSmsContent()
    {
        return this.smsContent;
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
        int v2_2;
        int v0_2 = ax3.b(ax3.b(ax3.b((this.step.hashCode() * 31), 31, this.taskSubId), 31, this.actionId), 31, this.smsContent);
        int v2_1 = this.baiRongRequestId;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        return (Boolean.hashCode(this.isBaiRongSingle) + ((v0_2 + v2_2) * 31));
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
        String v3 = this.smsContent;
        String v4 = this.baiRongRequestId;
        String v7_3 = this.isBaiRongSingle;
        StringBuilder v5_1 = new StringBuilder("PostMessageRetryPayload(step=");
        v5_1.append(v0_0);
        v5_1.append(", taskSubId=");
        v5_1.append(v1_0);
        v5_1.append(", actionId=");
        qq0.x(v5_1, v2, ", smsContent=", v3, ", baiRongRequestId=");
        v5_1.append(v4);
        v5_1.append(", isBaiRongSingle=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
