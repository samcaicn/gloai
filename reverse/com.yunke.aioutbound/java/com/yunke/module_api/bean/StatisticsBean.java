package com.yunke.module_api.bean;
public final class StatisticsBean implements java.io.Serializable {
    private final int cellPhoneCount;
    private final Integer connectedCallCount;
    private final Integer intentionCustomerCount;
    private final Integer outboundCallCount;
    private final Integer subTaskCount;
    private final Integer totalCallDuration;

    public StatisticsBean(Integer p1, Integer p2, Integer p3, Integer p4, int p5, Integer p6)
    {
        this.outboundCallCount = p1;
        this.connectedCallCount = p2;
        this.intentionCustomerCount = p3;
        this.totalCallDuration = p4;
        this.cellPhoneCount = p5;
        this.subTaskCount = p6;
        return;
    }

    public synthetic StatisticsBean(Integer p8, Integer p9, Integer p10, Integer p11, int p12, Integer p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 32) != 0) {
            p13 = Integer.valueOf(0);
        }
        this(p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.module_api.bean.StatisticsBean copy$default(com.yunke.module_api.bean.StatisticsBean p0, Integer p1, Integer p2, Integer p3, Integer p4, int p5, Integer p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.outboundCallCount;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.connectedCallCount;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.intentionCustomerCount;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.totalCallDuration;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.cellPhoneCount;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.subTaskCount;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final Integer component1()
    {
        return this.outboundCallCount;
    }

    public final Integer component2()
    {
        return this.connectedCallCount;
    }

    public final Integer component3()
    {
        return this.intentionCustomerCount;
    }

    public final Integer component4()
    {
        return this.totalCallDuration;
    }

    public final int component5()
    {
        return this.cellPhoneCount;
    }

    public final Integer component6()
    {
        return this.subTaskCount;
    }

    public final com.yunke.module_api.bean.StatisticsBean copy(Integer p1, Integer p2, Integer p3, Integer p4, int p5, Integer p6)
    {
        return new com.yunke.module_api.bean.StatisticsBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.StatisticsBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.outboundCallCount, ((com.yunke.module_api.bean.StatisticsBean) p5).outboundCallCount)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.connectedCallCount, ((com.yunke.module_api.bean.StatisticsBean) p5).connectedCallCount)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.intentionCustomerCount, ((com.yunke.module_api.bean.StatisticsBean) p5).intentionCustomerCount)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.totalCallDuration, ((com.yunke.module_api.bean.StatisticsBean) p5).totalCallDuration)) {
                                if (this.cellPhoneCount == ((com.yunke.module_api.bean.StatisticsBean) p5).cellPhoneCount) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.subTaskCount, ((com.yunke.module_api.bean.StatisticsBean) p5).subTaskCount)) {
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

    public final int getCellPhoneCount()
    {
        return this.cellPhoneCount;
    }

    public final Integer getConnectedCallCount()
    {
        return this.connectedCallCount;
    }

    public final Integer getIntentionCustomerCount()
    {
        return this.intentionCustomerCount;
    }

    public final Integer getOutboundCallCount()
    {
        return this.outboundCallCount;
    }

    public final Integer getSubTaskCount()
    {
        return this.subTaskCount;
    }

    public final Integer getTotalCallDuration()
    {
        return this.totalCallDuration;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.outboundCallCount;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v3_0;
        int v0_10 = (v0_9 * 31);
        int v3_6 = this.connectedCallCount;
        if (v3_6 != 0) {
            v3_0 = v3_6.hashCode();
        } else {
            v3_0 = 0;
        }
        int v3_2;
        int v0_2 = ((v0_10 + v3_0) * 31);
        int v3_1 = this.intentionCustomerCount;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        int v3_4;
        int v0_4 = ((v0_2 + v3_2) * 31);
        int v3_3 = this.totalCallDuration;
        if (v3_3 != 0) {
            v3_4 = v3_3.hashCode();
        } else {
            v3_4 = 0;
        }
        int v0_7 = s12.c(this.cellPhoneCount, ((v0_4 + v3_4) * 31), 31);
        Integer v4_1 = this.subTaskCount;
        if (v4_1 != null) {
            v1 = v4_1.hashCode();
        }
        return (v0_7 + v1);
    }

    public String toString()
    {
        String v0_0 = this.outboundCallCount;
        String v1_0 = this.connectedCallCount;
        Integer v2 = this.intentionCustomerCount;
        Integer v3 = this.totalCallDuration;
        int v4 = this.cellPhoneCount;
        String v7_3 = this.subTaskCount;
        StringBuilder v5_1 = new StringBuilder("StatisticsBean(outboundCallCount=");
        v5_1.append(v0_0);
        v5_1.append(", connectedCallCount=");
        v5_1.append(v1_0);
        v5_1.append(", intentionCustomerCount=");
        s12.x(v5_1, v2, ", totalCallDuration=", v3, ", cellPhoneCount=");
        v5_1.append(v4);
        v5_1.append(", subTaskCount=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
