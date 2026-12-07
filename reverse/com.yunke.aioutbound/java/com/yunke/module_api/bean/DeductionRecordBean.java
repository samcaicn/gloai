package com.yunke.module_api.bean;
public final class DeductionRecordBean implements java.io.Serializable {
    private final Integer amount;
    private final Integer callDuration;
    private final String callId;
    private final String callPhone;
    private final Integer callType;
    private final String deviceInfo;
    private final Integer largeModel;
    private final String sipType;
    private final Long turnOnTime;

    public DeductionRecordBean(String p1, String p2, Integer p3, String p4, Integer p5, Integer p6, Long p7, Integer p8, String p9)
    {
        this.callId = p1;
        this.callPhone = p2;
        this.callType = p3;
        this.sipType = p4;
        this.largeModel = p5;
        this.callDuration = p6;
        this.turnOnTime = p7;
        this.amount = p8;
        this.deviceInfo = p9;
        return;
    }

    public static synthetic com.yunke.module_api.bean.DeductionRecordBean copy$default(com.yunke.module_api.bean.DeductionRecordBean p0, String p1, String p2, Integer p3, String p4, Integer p5, Integer p6, Long p7, Integer p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.callId;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.callPhone;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.callType;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.sipType;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.largeModel;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.callDuration;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.turnOnTime;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.amount;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.deviceInfo;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.callId;
    }

    public final String component2()
    {
        return this.callPhone;
    }

    public final Integer component3()
    {
        return this.callType;
    }

    public final String component4()
    {
        return this.sipType;
    }

    public final Integer component5()
    {
        return this.largeModel;
    }

    public final Integer component6()
    {
        return this.callDuration;
    }

    public final Long component7()
    {
        return this.turnOnTime;
    }

    public final Integer component8()
    {
        return this.amount;
    }

    public final String component9()
    {
        return this.deviceInfo;
    }

    public final com.yunke.module_api.bean.DeductionRecordBean copy(String p1, String p2, Integer p3, String p4, Integer p5, Integer p6, Long p7, Integer p8, String p9)
    {
        return new com.yunke.module_api.bean.DeductionRecordBean(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.DeductionRecordBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callId, ((com.yunke.module_api.bean.DeductionRecordBean) p5).callId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.callPhone, ((com.yunke.module_api.bean.DeductionRecordBean) p5).callPhone)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callType, ((com.yunke.module_api.bean.DeductionRecordBean) p5).callType)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sipType, ((com.yunke.module_api.bean.DeductionRecordBean) p5).sipType)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.largeModel, ((com.yunke.module_api.bean.DeductionRecordBean) p5).largeModel)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.callDuration, ((com.yunke.module_api.bean.DeductionRecordBean) p5).callDuration)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.turnOnTime, ((com.yunke.module_api.bean.DeductionRecordBean) p5).turnOnTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.amount, ((com.yunke.module_api.bean.DeductionRecordBean) p5).amount)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.deviceInfo, ((com.yunke.module_api.bean.DeductionRecordBean) p5).deviceInfo)) {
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
            return 1;
        }
    }

    public final Integer getAmount()
    {
        return this.amount;
    }

    public final Integer getCallDuration()
    {
        return this.callDuration;
    }

    public final String getCallId()
    {
        return this.callId;
    }

    public final String getCallPhone()
    {
        return this.callPhone;
    }

    public final Integer getCallType()
    {
        return this.callType;
    }

    public final String getDeviceInfo()
    {
        return this.deviceInfo;
    }

    public final Integer getLargeModel()
    {
        return this.largeModel;
    }

    public final String getSipType()
    {
        return this.sipType;
    }

    public final Long getTurnOnTime()
    {
        return this.turnOnTime;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.callId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_13 = this.callPhone;
        if (v2_13 != 0) {
            v2_0 = v2_13.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.callType;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.sipType;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.largeModel;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.callDuration;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.turnOnTime;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.amount;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v0_15 = ((v0_13 + v2_12) * 31);
        String v3_1 = this.deviceInfo;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_15 + v1);
    }

    public String toString()
    {
        String v2_1 = this.callType;
        String v3 = this.sipType;
        Integer v4 = this.largeModel;
        Integer v5 = this.callDuration;
        Long v6 = this.turnOnTime;
        Integer v7 = this.amount;
        String v11_2 = this.deviceInfo;
        StringBuilder v0_1 = qq0.m("DeductionRecordBean(callId=", this.callId, ", callPhone=", this.callPhone, ", callType=");
        qq0.u(v0_1, v2_1, ", sipType=", v3, ", largeModel=");
        s12.x(v0_1, v4, ", callDuration=", v5, ", turnOnTime=");
        v0_1.append(v6);
        v0_1.append(", amount=");
        v0_1.append(v7);
        v0_1.append(", deviceInfo=");
        return ee.k(v0_1, v11_2, ")");
    }
}
