package com.yunke.lib_call.postcall.retry;
public final class NonTaskCallRetryPayload extends uk1 {
    private final String actionType;
    private final long callDuration;
    private final String callId;
    private final int callStatus;
    private final long callTime;
    private final String customerCompany;
    private final String customerName;
    private final String customerPhone;
    private final int dialogueRounds;
    private final int direction;
    private final int hangupType;
    private final Integer isTransferManual;
    private final Integer notConnectReason;
    private final String phone;
    private final com.yunke.lib_call.postcall.ReportStep step;

    public NonTaskCallRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, int p3, String p4, long p5, int p7, long p8, int p10, int p11, Integer p12, Integer p13, String p14, String p15, String p16, String p17)
    {
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p17.getClass();
        this.step = p1;
        this.callId = p2;
        this.direction = p3;
        this.phone = p4;
        this.callTime = p5;
        this.callStatus = p7;
        this.callDuration = p8;
        this.hangupType = p10;
        this.dialogueRounds = p11;
        this.notConnectReason = p12;
        this.isTransferManual = p13;
        this.customerName = p14;
        this.customerCompany = p15;
        this.customerPhone = p16;
        this.actionType = p17;
        return;
    }

    public synthetic NonTaskCallRetryPayload(com.yunke.lib_call.postcall.ReportStep p21, String p22, int p23, String p24, long p25, int p27, long p28, int p30, int p31, Integer p32, Integer p33, String p34, String p35, String p36, String p37, int p38, kotlin.jvm.internal.DefaultConstructorMarker p39)
    {
        com.yunke.lib_call.postcall.ReportStep v3;
        if ((p38 & 1) == 0) {
            v3 = p21;
        } else {
            v3 = com.yunke.lib_call.postcall.ReportStep.NON_TASK_CALL_REPORT;
        }
        int v13;
        if ((p38 & 256) == 0) {
            v13 = p31;
        } else {
            v13 = 0;
        }
        Integer v14;
        if ((p38 & 512) == 0) {
            v14 = p32;
        } else {
            v14 = 0;
        }
        Integer v15;
        if ((p38 & 1024) == 0) {
            v15 = p33;
        } else {
            v15 = 0;
        }
        String v16;
        if ((p38 & 2048) == 0) {
            v16 = p34;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p38 & 4096) == 0) {
            v17 = p35;
        } else {
            v17 = 0;
        }
        String v18;
        if ((p38 & 8192) == 0) {
            v18 = p36;
        } else {
            v18 = 0;
        }
        String v19;
        if ((p38 & 16384) == 0) {
            v19 = p37;
        } else {
            v19 = "CALL";
        }
        this(v3, p22, p23, p24, p25, p27, p28, p30, v13, v14, v15, v16, v17, v18, v19);
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload copy$default(com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload p16, com.yunke.lib_call.postcall.ReportStep p17, String p18, int p19, String p20, long p21, int p23, long p24, int p26, int p27, Integer p28, Integer p29, String p30, String p31, String p32, String p33, int p34, Object p35)
    {
        String v2_1;
        if ((p34 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.step;
        }
        String v3_1;
        if ((p34 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.callId;
        }
        int v4_1;
        if ((p34 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.direction;
        }
        String v5_1;
        if ((p34 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.phone;
        }
        long v6_1;
        if ((p34 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.callTime;
        }
        int v8_1;
        if ((p34 & 32) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.callStatus;
        }
        long v9_1;
        if ((p34 & 64) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.callDuration;
        }
        int v11_1;
        if ((p34 & 128) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.hangupType;
        }
        int v12_1;
        if ((p34 & 256) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.dialogueRounds;
        }
        Integer v13_1;
        if ((p34 & 512) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.notConnectReason;
        }
        Integer v14_1;
        if ((p34 & 1024) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.isTransferManual;
        }
        String v15_1;
        if ((p34 & 2048) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.customerName;
        }
        String v2_3;
        if ((p34 & 4096) == 0) {
            v2_3 = p31;
        } else {
            v2_3 = p16.customerCompany;
        }
        String v2_5;
        if ((p34 & 8192) == 0) {
            v2_5 = p32;
        } else {
            v2_5 = p16.customerPhone;
        }
        String v34_1;
        if ((p34 & 16384) == 0) {
            v34_1 = p33;
        } else {
            v34_1 = p16.actionType;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v8_1, v9_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v2_5, v34_1);
    }

    public final com.yunke.lib_call.postcall.ReportStep component1()
    {
        return this.step;
    }

    public final Integer component10()
    {
        return this.notConnectReason;
    }

    public final Integer component11()
    {
        return this.isTransferManual;
    }

    public final String component12()
    {
        return this.customerName;
    }

    public final String component13()
    {
        return this.customerCompany;
    }

    public final String component14()
    {
        return this.customerPhone;
    }

    public final String component15()
    {
        return this.actionType;
    }

    public final String component2()
    {
        return this.callId;
    }

    public final int component3()
    {
        return this.direction;
    }

    public final String component4()
    {
        return this.phone;
    }

    public final long component5()
    {
        return this.callTime;
    }

    public final int component6()
    {
        return this.callStatus;
    }

    public final long component7()
    {
        return this.callDuration;
    }

    public final int component8()
    {
        return this.hangupType;
    }

    public final int component9()
    {
        return this.dialogueRounds;
    }

    public final com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload copy(com.yunke.lib_call.postcall.ReportStep p19, String p20, int p21, String p22, long p23, int p25, long p26, int p28, int p29, Integer p30, Integer p31, String p32, String p33, String p34, String p35)
    {
        p19.getClass();
        p20.getClass();
        p22.getClass();
        p35.getClass();
        return new com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload(p19, p20, p21, p22, p23, p25, p26, p28, p29, p30, p31, p32, p33, p34, p35);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload)) {
                if (this.step == ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).step) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.callId, ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).callId)) {
                        if (this.direction == ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).direction) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).phone)) {
                                if (this.callTime == ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).callTime) {
                                    if (this.callStatus == ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).callStatus) {
                                        if (this.callDuration == ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).callDuration) {
                                            if (this.hangupType == ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).hangupType) {
                                                if (this.dialogueRounds == ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).dialogueRounds) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.notConnectReason, ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).notConnectReason)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.isTransferManual, ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).isTransferManual)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).customerName)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerCompany, ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).customerCompany)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerPhone, ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).customerPhone)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.actionType, ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) p8).actionType)) {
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

    public final String getActionType()
    {
        return this.actionType;
    }

    public final long getCallDuration()
    {
        return this.callDuration;
    }

    public final String getCallId()
    {
        return this.callId;
    }

    public final int getCallStatus()
    {
        return this.callStatus;
    }

    public final long getCallTime()
    {
        return this.callTime;
    }

    public final String getCustomerCompany()
    {
        return this.customerCompany;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final String getCustomerPhone()
    {
        return this.customerPhone;
    }

    public final int getDialogueRounds()
    {
        return this.dialogueRounds;
    }

    public final int getDirection()
    {
        return this.direction;
    }

    public final int getHangupType()
    {
        return this.hangupType;
    }

    public final Integer getNotConnectReason()
    {
        return this.notConnectReason;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public com.yunke.lib_call.postcall.ReportStep getStep()
    {
        return this.step;
    }

    public int hashCode()
    {
        String v2_7;
        int v0_8 = s12.c(this.dialogueRounds, s12.c(this.hangupType, ee.b(s12.c(this.callStatus, ee.b(ax3.b(s12.c(this.direction, ax3.b((this.step.hashCode() * 31), 31, this.callId), 31), 31, this.phone), 31, this.callTime), 31), 31, this.callDuration), 31), 31);
        String v2_6 = this.notConnectReason;
        int v3 = 0;
        if (v2_6 != null) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        String v2_9;
        int v0_10 = ((v0_8 + v2_7) * 31);
        String v2_8 = this.isTransferManual;
        if (v2_8 != null) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        String v2_11;
        int v0_13 = ((v0_10 + v2_9) * 31);
        String v2_10 = this.customerName;
        if (v2_10 != null) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        String v2_14;
        int v0_15 = ((v0_13 + v2_11) * 31);
        String v2_13 = this.customerCompany;
        if (v2_13 != null) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v0_17 = ((v0_15 + v2_14) * 31);
        String v2_15 = this.customerPhone;
        if (v2_15 != null) {
            v3 = v2_15.hashCode();
        }
        return (this.actionType.hashCode() + ((v0_17 + v3) * 31));
    }

    public final Integer isTransferManual()
    {
        return this.isTransferManual;
    }

    public String toString()
    {
        String v1_0 = this.step;
        String v2_0 = this.callId;
        String v3_0 = this.direction;
        String v4_0 = this.phone;
        long v5 = this.callTime;
        int v7 = this.callStatus;
        long v8 = this.callDuration;
        int v10 = this.hangupType;
        int v11 = this.dialogueRounds;
        Integer v12 = this.notConnectReason;
        Integer v13 = this.isTransferManual;
        String v15 = this.customerCompany;
        String v16 = this.customerName;
        String v18_1 = this.actionType;
        String v17 = this.customerPhone;
        String v0_3 = new StringBuilder("NonTaskCallRetryPayload(step=");
        v0_3.append(v1_0);
        v0_3.append(", callId=");
        v0_3.append(v2_0);
        v0_3.append(", direction=");
        qq0.t(v0_3, v3_0, ", phone=", v4_0, ", callTime=");
        v0_3.append(v5);
        v0_3.append(", callStatus=");
        v0_3.append(v7);
        ec4.s(v0_3, ", callDuration=", v8, ", hangupType=");
        ax3.B(v0_3, v10, ", dialogueRounds=", v11, ", notConnectReason=");
        s12.x(v0_3, v12, ", isTransferManual=", v13, ", customerName=");
        qq0.x(v0_3, v16, ", customerCompany=", v15, ", customerPhone=");
        return s12.l(v0_3, v17, ", actionType=", v18_1, ")");
    }
}
