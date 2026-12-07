package com.yunke.lib_call.postcall.retry;
public final class ChannelRetryPayload extends uk1 {
    private final String actionId;
    private final Integer statusCategory;
    private final String statusName;
    private final com.yunke.lib_call.postcall.ReportStep step;

    public ChannelRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, Integer p3, String p4)
    {
        p1.getClass();
        p2.getClass();
        this.step = p1;
        this.actionId = p2;
        this.statusCategory = p3;
        this.statusName = p4;
        return;
    }

    public synthetic ChannelRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, Integer p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = com.yunke.lib_call.postcall.ReportStep.CHANNEL;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.retry.ChannelRetryPayload copy$default(com.yunke.lib_call.postcall.retry.ChannelRetryPayload p0, com.yunke.lib_call.postcall.ReportStep p1, String p2, Integer p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.step;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.actionId;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.statusCategory;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.statusName;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final com.yunke.lib_call.postcall.ReportStep component1()
    {
        return this.step;
    }

    public final String component2()
    {
        return this.actionId;
    }

    public final Integer component3()
    {
        return this.statusCategory;
    }

    public final String component4()
    {
        return this.statusName;
    }

    public final com.yunke.lib_call.postcall.retry.ChannelRetryPayload copy(com.yunke.lib_call.postcall.ReportStep p1, String p2, Integer p3, String p4)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.lib_call.postcall.retry.ChannelRetryPayload;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.postcall.retry.ChannelRetryPayload)) {
                if (this.step == ((com.yunke.lib_call.postcall.retry.ChannelRetryPayload) p5).step) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.actionId, ((com.yunke.lib_call.postcall.retry.ChannelRetryPayload) p5).actionId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.statusCategory, ((com.yunke.lib_call.postcall.retry.ChannelRetryPayload) p5).statusCategory)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.statusName, ((com.yunke.lib_call.postcall.retry.ChannelRetryPayload) p5).statusName)) {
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

    public final String getActionId()
    {
        return this.actionId;
    }

    public final Integer getStatusCategory()
    {
        return this.statusCategory;
    }

    public final String getStatusName()
    {
        return this.statusName;
    }

    public com.yunke.lib_call.postcall.ReportStep getStep()
    {
        return this.step;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_6 = ax3.b((this.step.hashCode() * 31), 31, this.actionId);
        int v2_2 = this.statusCategory;
        int v3 = 0;
        if (v2_2 != 0) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_6 + v2_0) * 31);
        String v4_1 = this.statusName;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_2 + v3);
    }

    public String toString()
    {
        String v0_0 = this.step;
        String v1 = this.actionId;
        Integer v2 = this.statusCategory;
        String v5_3 = this.statusName;
        StringBuilder v3_1 = new StringBuilder("ChannelRetryPayload(step=");
        v3_1.append(v0_0);
        v3_1.append(", actionId=");
        v3_1.append(v1);
        v3_1.append(", statusCategory=");
        v3_1.append(v2);
        v3_1.append(", statusName=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
