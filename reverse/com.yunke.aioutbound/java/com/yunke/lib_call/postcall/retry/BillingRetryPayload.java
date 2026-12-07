package com.yunke.lib_call.postcall.retry;
public final class BillingRetryPayload extends uk1 {
    private final String actionId;
    private final String bleDeviceNo;
    private final String businessPhone;
    private final long callDisconnectedTime;
    private final long callDurationMs;
    private final int callTypeApi;
    private final int largeModel;
    private final long manualDuration;
    private final long startCallTime;
    private final long startConnectedTime;
    private final com.yunke.lib_call.postcall.ReportStep step;
    private final boolean useSipMode;

    public BillingRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, long p4, long p6, long p8, long p10, int p12, int p13, long p14, boolean p16, String p17)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        this.step = p1;
        this.actionId = p2;
        this.businessPhone = p3;
        this.startCallTime = p4;
        this.startConnectedTime = p6;
        this.callDurationMs = p8;
        this.callDisconnectedTime = p10;
        this.largeModel = p12;
        this.callTypeApi = p13;
        this.manualDuration = p14;
        this.useSipMode = p16;
        this.bleDeviceNo = p17;
        return;
    }

    public synthetic BillingRetryPayload(com.yunke.lib_call.postcall.ReportStep p20, String p21, String p22, long p23, long p25, long p27, long p29, int p31, int p32, long p33, boolean p35, String p36, int p37, kotlin.jvm.internal.DefaultConstructorMarker p38)
    {
        com.yunke.lib_call.postcall.ReportStep v2;
        if ((p37 & 1) == 0) {
            v2 = p20;
        } else {
            v2 = com.yunke.lib_call.postcall.ReportStep.BILLING;
        }
        this(v2, p21, p22, p23, p25, p27, p29, p31, p32, p33, p35, p36);
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.retry.BillingRetryPayload copy$default(com.yunke.lib_call.postcall.retry.BillingRetryPayload p16, com.yunke.lib_call.postcall.ReportStep p17, String p18, String p19, long p20, long p22, long p24, long p26, int p28, int p29, long p30, boolean p32, String p33, int p34, Object p35)
    {
        long v2_1;
        if ((p34 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.step;
        }
        String v3_1;
        if ((p34 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.actionId;
        }
        String v4_1;
        if ((p34 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.businessPhone;
        }
        long v5_1;
        if ((p34 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.startCallTime;
        }
        long v7_1;
        if ((p34 & 16) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.startConnectedTime;
        }
        long v9_1;
        if ((p34 & 32) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.callDurationMs;
        }
        long v11_1;
        if ((p34 & 64) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.callDisconnectedTime;
        }
        int v13_1;
        if ((p34 & 128) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.largeModel;
        }
        int v14_1;
        if ((p34 & 256) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.callTypeApi;
        }
        long v2_2;
        if ((p34 & 512) == 0) {
            v2_2 = p30;
        } else {
            v2_2 = p16.manualDuration;
        }
        boolean v15_2;
        if ((p34 & 1024) == 0) {
            v15_2 = p32;
        } else {
            v15_2 = p16.useSipMode;
        }
        String v34_1;
        if ((p34 & 2048) == 0) {
            v34_1 = p33;
        } else {
            v34_1 = p16.bleDeviceNo;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v7_1, v9_1, v11_1, v13_1, v14_1, v2_2, v15_2, v34_1);
    }

    public final com.yunke.lib_call.postcall.ReportStep component1()
    {
        return this.step;
    }

    public final long component10()
    {
        return this.manualDuration;
    }

    public final boolean component11()
    {
        return this.useSipMode;
    }

    public final String component12()
    {
        return this.bleDeviceNo;
    }

    public final String component2()
    {
        return this.actionId;
    }

    public final String component3()
    {
        return this.businessPhone;
    }

    public final long component4()
    {
        return this.startCallTime;
    }

    public final long component5()
    {
        return this.startConnectedTime;
    }

    public final long component6()
    {
        return this.callDurationMs;
    }

    public final long component7()
    {
        return this.callDisconnectedTime;
    }

    public final int component8()
    {
        return this.largeModel;
    }

    public final int component9()
    {
        return this.callTypeApi;
    }

    public final com.yunke.lib_call.postcall.retry.BillingRetryPayload copy(com.yunke.lib_call.postcall.ReportStep p19, String p20, String p21, long p22, long p24, long p26, long p28, int p30, int p31, long p32, boolean p34, String p35)
    {
        p19.getClass();
        p20.getClass();
        p21.getClass();
        return new com.yunke.lib_call.postcall.retry.BillingRetryPayload(p19, p20, p21, p22, p24, p26, p28, p30, p31, p32, p34, p35);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_call.postcall.retry.BillingRetryPayload)) {
                if (this.step == ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).step) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.actionId, ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).actionId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.businessPhone, ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).businessPhone)) {
                            if (this.startCallTime == ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).startCallTime) {
                                if (this.startConnectedTime == ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).startConnectedTime) {
                                    if (this.callDurationMs == ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).callDurationMs) {
                                        if (this.callDisconnectedTime == ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).callDisconnectedTime) {
                                            if (this.largeModel == ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).largeModel) {
                                                if (this.callTypeApi == ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).callTypeApi) {
                                                    if (this.manualDuration == ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).manualDuration) {
                                                        if (this.useSipMode == ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).useSipMode) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.bleDeviceNo, ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) p8).bleDeviceNo)) {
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

    public final String getActionId()
    {
        return this.actionId;
    }

    public final String getBleDeviceNo()
    {
        return this.bleDeviceNo;
    }

    public final String getBusinessPhone()
    {
        return this.businessPhone;
    }

    public final long getCallDisconnectedTime()
    {
        return this.callDisconnectedTime;
    }

    public final long getCallDurationMs()
    {
        return this.callDurationMs;
    }

    public final int getCallTypeApi()
    {
        return this.callTypeApi;
    }

    public final int getLargeModel()
    {
        return this.largeModel;
    }

    public final long getManualDuration()
    {
        return this.manualDuration;
    }

    public final long getStartCallTime()
    {
        return this.startCallTime;
    }

    public final long getStartConnectedTime()
    {
        return this.startConnectedTime;
    }

    public com.yunke.lib_call.postcall.ReportStep getStep()
    {
        return this.step;
    }

    public final boolean getUseSipMode()
    {
        return this.useSipMode;
    }

    public int hashCode()
    {
        int v4_2;
        int v0_10 = qq0.c(ee.b(s12.c(this.callTypeApi, s12.c(this.largeModel, ee.b(ee.b(ee.b(ee.b(ax3.b(ax3.b((this.step.hashCode() * 31), 31, this.actionId), 31, this.businessPhone), 31, this.startCallTime), 31, this.startConnectedTime), 31, this.callDurationMs), 31, this.callDisconnectedTime), 31), 31), 31, this.manualDuration), 31, this.useSipMode);
        int v4_1 = this.bleDeviceNo;
        if (v4_1 != 0) {
            v4_2 = v4_1.hashCode();
        } else {
            v4_2 = 0;
        }
        return (v0_10 + v4_2);
    }

    public String toString()
    {
        String v1_0 = this.step;
        String v2_0 = this.actionId;
        String v3 = this.businessPhone;
        long v4 = this.startCallTime;
        long v6 = this.startConnectedTime;
        long v8 = this.callDurationMs;
        long v10 = this.callDisconnectedTime;
        int v12 = this.largeModel;
        int v13 = this.callTypeApi;
        long v16 = this.manualDuration;
        boolean v14_1 = this.useSipMode;
        String v18_1 = this.bleDeviceNo;
        StringBuilder v15_1 = new StringBuilder("BillingRetryPayload(step=");
        v15_1.append(v1_0);
        v15_1.append(", actionId=");
        v15_1.append(v2_0);
        v15_1.append(", businessPhone=");
        v15_1.append(v3);
        v15_1.append(", startCallTime=");
        v15_1.append(v4);
        ec4.s(v15_1, ", startConnectedTime=", v6, ", callDurationMs=");
        v15_1.append(v8);
        ec4.s(v15_1, ", callDisconnectedTime=", v10, ", largeModel=");
        ax3.B(v15_1, v12, ", callTypeApi=", v13, ", manualDuration=");
        v15_1.append(v16);
        v15_1.append(", useSipMode=");
        v15_1.append(v14_1);
        return ee.l(v15_1, ", bleDeviceNo=", v18_1, ")");
    }
}
