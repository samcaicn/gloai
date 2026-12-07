package com.yunke.module_api.bean;
public final class ConsumptionBean implements java.io.Serializable {
    private final int amount;
    private final String callId;
    private final String callPhone;
    private final long callTime;
    private final long createTime;
    private String createTimeStr;
    private final int deductStrategy;
    private final Integer largeModel;
    private final int minutes;
    private final int minutesType;
    private final int payStatus;
    private final int remainingMinutes;
    private final long turnOnTime;
    private String turnOnTimeStr;

    public ConsumptionBean(String p1, long p2, long p4, long p6, int p8, int p9, int p10, int p11, int p12, String p13, int p14, Integer p15)
    {
        p1.getClass();
        this.callId = p1;
        this.turnOnTime = p2;
        this.createTime = p4;
        this.callTime = p6;
        this.minutesType = p8;
        this.amount = p9;
        this.remainingMinutes = p10;
        this.minutes = p11;
        this.payStatus = p12;
        this.callPhone = p13;
        this.deductStrategy = p14;
        this.largeModel = p15;
        this.turnOnTimeStr = "";
        this.createTimeStr = "";
        return;
    }

    public synthetic ConsumptionBean(String p20, long p21, long p23, long p25, int p27, int p28, int p29, int p30, int p31, String p32, int p33, Integer p34, int p35, kotlin.jvm.internal.DefaultConstructorMarker p36)
    {
        String v16;
        if ((p35 & 512) == 0) {
            v16 = p32;
        } else {
            v16 = 0;
        }
        int v17;
        if ((p35 & 1024) == 0) {
            v17 = p33;
        } else {
            v17 = 0;
        }
        Integer v18;
        if ((p35 & 2048) == 0) {
            v18 = p34;
        } else {
            v18 = 0;
        }
        this(p20, p21, p23, p25, p27, p28, p29, p30, p31, v16, v17, v18);
        return;
    }

    public static synthetic com.yunke.module_api.bean.ConsumptionBean copy$default(com.yunke.module_api.bean.ConsumptionBean p16, String p17, long p18, long p20, long p22, int p24, int p25, int p26, int p27, int p28, String p29, int p30, Integer p31, int p32, Object p33)
    {
        String v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.callId;
        }
        long v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.turnOnTime;
        }
        long v5_1;
        if ((p32 & 4) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.createTime;
        }
        long v7_1;
        if ((p32 & 8) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.callTime;
        }
        int v9_1;
        if ((p32 & 16) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.minutesType;
        }
        int v10_1;
        if ((p32 & 32) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.amount;
        }
        int v11_1;
        if ((p32 & 64) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.remainingMinutes;
        }
        int v12_1;
        if ((p32 & 128) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.minutes;
        }
        int v13_1;
        if ((p32 & 256) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.payStatus;
        }
        String v14_1;
        if ((p32 & 512) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.callPhone;
        }
        int v15_1;
        if ((p32 & 1024) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.deductStrategy;
        }
        Integer v32_1;
        if ((p32 & 2048) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.largeModel;
        }
        return p16.copy(v2_1, v3_1, v5_1, v7_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final String component1()
    {
        return this.callId;
    }

    public final String component10()
    {
        return this.callPhone;
    }

    public final int component11()
    {
        return this.deductStrategy;
    }

    public final Integer component12()
    {
        return this.largeModel;
    }

    public final long component2()
    {
        return this.turnOnTime;
    }

    public final long component3()
    {
        return this.createTime;
    }

    public final long component4()
    {
        return this.callTime;
    }

    public final int component5()
    {
        return this.minutesType;
    }

    public final int component6()
    {
        return this.amount;
    }

    public final int component7()
    {
        return this.remainingMinutes;
    }

    public final int component8()
    {
        return this.minutes;
    }

    public final int component9()
    {
        return this.payStatus;
    }

    public final com.yunke.module_api.bean.ConsumptionBean copy(String p17, long p18, long p20, long p22, int p24, int p25, int p26, int p27, int p28, String p29, int p30, Integer p31)
    {
        p17.getClass();
        return new com.yunke.module_api.bean.ConsumptionBean(p17, p18, p20, p22, p24, p25, p26, p27, p28, p29, p30, p31);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.ConsumptionBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callId, ((com.yunke.module_api.bean.ConsumptionBean) p8).callId)) {
                    if (this.turnOnTime == ((com.yunke.module_api.bean.ConsumptionBean) p8).turnOnTime) {
                        if (this.createTime == ((com.yunke.module_api.bean.ConsumptionBean) p8).createTime) {
                            if (this.callTime == ((com.yunke.module_api.bean.ConsumptionBean) p8).callTime) {
                                if (this.minutesType == ((com.yunke.module_api.bean.ConsumptionBean) p8).minutesType) {
                                    if (this.amount == ((com.yunke.module_api.bean.ConsumptionBean) p8).amount) {
                                        if (this.remainingMinutes == ((com.yunke.module_api.bean.ConsumptionBean) p8).remainingMinutes) {
                                            if (this.minutes == ((com.yunke.module_api.bean.ConsumptionBean) p8).minutes) {
                                                if (this.payStatus == ((com.yunke.module_api.bean.ConsumptionBean) p8).payStatus) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.callPhone, ((com.yunke.module_api.bean.ConsumptionBean) p8).callPhone)) {
                                                        if (this.deductStrategy == ((com.yunke.module_api.bean.ConsumptionBean) p8).deductStrategy) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.largeModel, ((com.yunke.module_api.bean.ConsumptionBean) p8).largeModel)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getAmount()
    {
        return this.amount;
    }

    public final String getCallId()
    {
        return this.callId;
    }

    public final String getCallPhone()
    {
        return this.callPhone;
    }

    public final long getCallTime()
    {
        return this.callTime;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final String getCreateTimeStr()
    {
        return this.createTimeStr;
    }

    public final int getDeductStrategy()
    {
        return this.deductStrategy;
    }

    public final Integer getLargeModel()
    {
        return this.largeModel;
    }

    public final int getMinutes()
    {
        return this.minutes;
    }

    public final int getMinutesType()
    {
        return this.minutesType;
    }

    public final int getPayStatus()
    {
        return this.payStatus;
    }

    public final int getRemainingMinutes()
    {
        return this.remainingMinutes;
    }

    public final long getTurnOnTime()
    {
        return this.turnOnTime;
    }

    public final String getTurnOnTimeStr()
    {
        return this.turnOnTimeStr;
    }

    public int hashCode()
    {
        int v2_7;
        int v0_8 = s12.c(this.payStatus, s12.c(this.minutes, s12.c(this.remainingMinutes, s12.c(this.amount, s12.c(this.minutesType, ee.b(ee.b(ee.b((this.callId.hashCode() * 31), 31, this.turnOnTime), 31, this.createTime), 31, this.callTime), 31), 31), 31), 31), 31);
        int v2_6 = this.callPhone;
        int v3 = 0;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v0_11 = s12.c(this.deductStrategy, ((v0_8 + v2_7) * 31), 31);
        Integer v4_1 = this.largeModel;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_11 + v3);
    }

    public final void setCreateTimeStr(String p1)
    {
        p1.getClass();
        this.createTimeStr = p1;
        return;
    }

    public final void setTurnOnTimeStr(String p1)
    {
        p1.getClass();
        this.turnOnTimeStr = p1;
        return;
    }

    public String toString()
    {
        long v4 = this.createTime;
        long v6 = this.callTime;
        int v8 = this.minutesType;
        int v9 = this.amount;
        int v10 = this.remainingMinutes;
        int v11 = this.minutes;
        int v12 = this.payStatus;
        String v13 = this.callPhone;
        int v14 = this.deductStrategy;
        Integer v16_1 = this.largeModel;
        String v0_3 = ec4.g(this.turnOnTime, "ConsumptionBean(callId=", this.callId, ", turnOnTime=");
        ec4.s(v0_3, ", createTime=", v4, ", callTime=");
        v0_3.append(v6);
        v0_3.append(", minutesType=");
        v0_3.append(v8);
        v0_3.append(", amount=");
        v0_3.append(v9);
        v0_3.append(", remainingMinutes=");
        v0_3.append(v10);
        v0_3.append(", minutes=");
        v0_3.append(v11);
        v0_3.append(", payStatus=");
        v0_3.append(v12);
        v0_3.append(", callPhone=");
        v0_3.append(v13);
        v0_3.append(", deductStrategy=");
        v0_3.append(v14);
        v0_3.append(", largeModel=");
        v0_3.append(v16_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}
