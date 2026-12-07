package com.yunke.lib_call.remote;
public final class PayloadData implements java.io.Serializable {
    public static final x93 Companion;
    private final Integer actualAmount;
    private final Integer isPaused;
    private final String orderNo;
    private final String provider;
    private final String pushTitle;
    private final Integer rechargePoints;
    private final String recordId;
    private final String taskId;
    private final String taskName;
    private final Integer value;
    private final String voiceId;

    static PayloadData()
    {
        com.yunke.lib_call.remote.PayloadData.Companion = new x93();
        return;
    }

    public PayloadData(Integer p1, String p2, String p3, String p4, Integer p5, String p6, String p7, Integer p8, Integer p9, String p10, String p11)
    {
        this.isPaused = p1;
        this.pushTitle = p2;
        this.taskName = p3;
        this.taskId = p4;
        this.value = p5;
        this.recordId = p6;
        this.orderNo = p7;
        this.rechargePoints = p8;
        this.actualAmount = p9;
        this.provider = p10;
        this.voiceId = p11;
        return;
    }

    public synthetic PayloadData(Integer p2, String p3, String p4, String p5, Integer p6, String p7, String p8, Integer p9, Integer p10, String p11, String p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 32) != 0) {
            p7 = 0;
        }
        if ((p13 & 64) != 0) {
            p8 = 0;
        }
        if ((p13 & 128) != 0) {
            p9 = 0;
        }
        if ((p13 & 256) != 0) {
            p10 = 0;
        }
        if ((p13 & 512) != 0) {
            p11 = 0;
        }
        if ((p13 & 1024) != 0) {
            p12 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.lib_call.remote.PayloadData copy$default(com.yunke.lib_call.remote.PayloadData p0, Integer p1, String p2, String p3, String p4, Integer p5, String p6, String p7, Integer p8, Integer p9, String p10, String p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.isPaused;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.pushTitle;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.taskName;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.taskId;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.value;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.recordId;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.orderNo;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.rechargePoints;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.actualAmount;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.provider;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.voiceId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final Integer component1()
    {
        return this.isPaused;
    }

    public final String component10()
    {
        return this.provider;
    }

    public final String component11()
    {
        return this.voiceId;
    }

    public final String component2()
    {
        return this.pushTitle;
    }

    public final String component3()
    {
        return this.taskName;
    }

    public final String component4()
    {
        return this.taskId;
    }

    public final Integer component5()
    {
        return this.value;
    }

    public final String component6()
    {
        return this.recordId;
    }

    public final String component7()
    {
        return this.orderNo;
    }

    public final Integer component8()
    {
        return this.rechargePoints;
    }

    public final Integer component9()
    {
        return this.actualAmount;
    }

    public final com.yunke.lib_call.remote.PayloadData copy(Integer p1, String p2, String p3, String p4, Integer p5, String p6, String p7, Integer p8, Integer p9, String p10, String p11)
    {
        return new com.yunke.lib_call.remote.PayloadData(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.remote.PayloadData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.isPaused, ((com.yunke.lib_call.remote.PayloadData) p5).isPaused)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pushTitle, ((com.yunke.lib_call.remote.PayloadData) p5).pushTitle)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskName, ((com.yunke.lib_call.remote.PayloadData) p5).taskName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.lib_call.remote.PayloadData) p5).taskId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.yunke.lib_call.remote.PayloadData) p5).value)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordId, ((com.yunke.lib_call.remote.PayloadData) p5).recordId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.orderNo, ((com.yunke.lib_call.remote.PayloadData) p5).orderNo)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.rechargePoints, ((com.yunke.lib_call.remote.PayloadData) p5).rechargePoints)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.actualAmount, ((com.yunke.lib_call.remote.PayloadData) p5).actualAmount)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.provider, ((com.yunke.lib_call.remote.PayloadData) p5).provider)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceId, ((com.yunke.lib_call.remote.PayloadData) p5).voiceId)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final Integer getActualAmount()
    {
        return this.actualAmount;
    }

    public final String getOrderNo()
    {
        return this.orderNo;
    }

    public final String getProvider()
    {
        return this.provider;
    }

    public final String getPushTitle()
    {
        return this.pushTitle;
    }

    public final Integer getRechargePoints()
    {
        return this.rechargePoints;
    }

    public final String getRecordId()
    {
        return this.recordId;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final String getTaskName()
    {
        return this.taskName;
    }

    public final Integer getValue()
    {
        return this.value;
    }

    public final String getVoiceId()
    {
        return this.voiceId;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.isPaused;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_17 = this.pushTitle;
        if (v2_17 != 0) {
            v2_0 = v2_17.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.taskName;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.taskId;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.value;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.recordId;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.orderNo;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.rechargePoints;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.actualAmount;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        int v2_15 = this.provider;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v0_20 = ((v0_18 + v2_16) * 31);
        String v3_1 = this.voiceId;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_20 + v1);
    }

    public final Integer isPaused()
    {
        return this.isPaused;
    }

    public String toString()
    {
        String v0_0 = this.isPaused;
        String v1_0 = this.pushTitle;
        String v2 = this.taskName;
        String v3 = this.taskId;
        Integer v4 = this.value;
        String v5 = this.recordId;
        String v6 = this.orderNo;
        Integer v7 = this.rechargePoints;
        Integer v8 = this.actualAmount;
        String v9 = this.provider;
        String v12_1 = this.voiceId;
        StringBuilder v10_1 = new StringBuilder("PayloadData(isPaused=");
        v10_1.append(v0_0);
        v10_1.append(", pushTitle=");
        v10_1.append(v1_0);
        v10_1.append(", taskName=");
        qq0.x(v10_1, v2, ", taskId=", v3, ", value=");
        qq0.u(v10_1, v4, ", recordId=", v5, ", orderNo=");
        qq0.w(v10_1, v6, ", rechargePoints=", v7, ", actualAmount=");
        qq0.u(v10_1, v8, ", provider=", v9, ", voiceId=");
        return ee.k(v10_1, v12_1, ")");
    }
}
