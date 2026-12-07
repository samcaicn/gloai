package com.yunke.lib_call.postcall.retry;
public final class TaskStatusRetryPayload extends uk1 {
    private final String actionId;
    private final String baiRongRequestId;
    private final long callDurationMs;
    private final String cellphone;
    private final boolean customerConnected;
    private final int dialogueRounds;
    private final String hangUpTypeApi;
    private final boolean isBaiRongSingle;
    private final Integer notConnectedReason;
    private final long startCallTime;
    private final long startConnectedTime;
    private final com.yunke.lib_call.postcall.ReportStep step;
    private final String taskSubId;
    private final String unconnectedRecordPath;

    public TaskStatusRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, String p3, String p4, String p5, boolean p6, boolean p7, String p8, int p9, long p10, long p12, long p14, Integer p16, String p17)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p8.getClass();
        this.step = p1;
        this.actionId = p2;
        this.taskSubId = p3;
        this.cellphone = p4;
        this.baiRongRequestId = p5;
        this.isBaiRongSingle = p6;
        this.customerConnected = p7;
        this.hangUpTypeApi = p8;
        this.dialogueRounds = p9;
        this.startCallTime = p10;
        this.startConnectedTime = p12;
        this.callDurationMs = p14;
        this.notConnectedReason = p16;
        this.unconnectedRecordPath = p17;
        return;
    }

    public synthetic TaskStatusRetryPayload(com.yunke.lib_call.postcall.ReportStep p21, String p22, String p23, String p24, String p25, boolean p26, boolean p27, String p28, int p29, long p30, long p32, long p34, Integer p36, String p37, int p38, kotlin.jvm.internal.DefaultConstructorMarker p39)
    {
        com.yunke.lib_call.postcall.ReportStep v3;
        if ((p38 & 1) == 0) {
            v3 = p21;
        } else {
            v3 = com.yunke.lib_call.postcall.ReportStep.TASK_STATUS;
        }
        String v6;
        if ((p38 & 8) == 0) {
            v6 = p24;
        } else {
            v6 = "";
        }
        Integer v18;
        if ((p38 & 4096) == 0) {
            v18 = p36;
        } else {
            v18 = 0;
        }
        long v12;
        long v14;
        String v5;
        String v4;
        String v10;
        boolean v8;
        boolean v9;
        long v16;
        String v19;
        String v7;
        com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload v2_1;
        int v11;
        if ((p38 & 8192) == 0) {
            v19 = p37;
            v2_1 = this;
            v4 = p22;
            v5 = p23;
            v7 = p25;
            v8 = p26;
            v9 = p27;
            v10 = p28;
            v11 = p29;
            v12 = p30;
            v14 = p32;
            v16 = p34;
        } else {
            v19 = 0;
            v4 = p22;
            v5 = p23;
            v7 = p25;
            v8 = p26;
            v9 = p27;
            v10 = p28;
            v11 = p29;
            v12 = p30;
            v14 = p32;
            v16 = p34;
            v2_1 = this;
        }
        v2_1(v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v14, v16, v18, v19);
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload copy$default(com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload p16, com.yunke.lib_call.postcall.ReportStep p17, String p18, String p19, String p20, String p21, boolean p22, boolean p23, String p24, int p25, long p26, long p28, long p30, Integer p32, String p33, int p34, Object p35)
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
            v4_1 = p16.taskSubId;
        }
        String v5_1;
        if ((p34 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.cellphone;
        }
        String v6_1;
        if ((p34 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.baiRongRequestId;
        }
        boolean v7_1;
        if ((p34 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.isBaiRongSingle;
        }
        boolean v8_1;
        if ((p34 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.customerConnected;
        }
        String v9_1;
        if ((p34 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.hangUpTypeApi;
        }
        int v10_1;
        if ((p34 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.dialogueRounds;
        }
        long v11_1;
        if ((p34 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.startCallTime;
        }
        long v13_1;
        if ((p34 & 1024) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.startConnectedTime;
        }
        long v2_2;
        if ((p34 & 2048) == 0) {
            v2_2 = p30;
        } else {
            v2_2 = p16.callDurationMs;
        }
        Integer v15_2;
        if ((p34 & 4096) == 0) {
            v15_2 = p32;
        } else {
            v15_2 = p16.notConnectedReason;
        }
        String v34_1;
        if ((p34 & 8192) == 0) {
            v34_1 = p33;
        } else {
            v34_1 = p16.unconnectedRecordPath;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v13_1, v2_2, v15_2, v34_1);
    }

    public final com.yunke.lib_call.postcall.ReportStep component1()
    {
        return this.step;
    }

    public final long component10()
    {
        return this.startCallTime;
    }

    public final long component11()
    {
        return this.startConnectedTime;
    }

    public final long component12()
    {
        return this.callDurationMs;
    }

    public final Integer component13()
    {
        return this.notConnectedReason;
    }

    public final String component14()
    {
        return this.unconnectedRecordPath;
    }

    public final String component2()
    {
        return this.actionId;
    }

    public final String component3()
    {
        return this.taskSubId;
    }

    public final String component4()
    {
        return this.cellphone;
    }

    public final String component5()
    {
        return this.baiRongRequestId;
    }

    public final boolean component6()
    {
        return this.isBaiRongSingle;
    }

    public final boolean component7()
    {
        return this.customerConnected;
    }

    public final String component8()
    {
        return this.hangUpTypeApi;
    }

    public final int component9()
    {
        return this.dialogueRounds;
    }

    public final com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload copy(com.yunke.lib_call.postcall.ReportStep p19, String p20, String p21, String p22, String p23, boolean p24, boolean p25, String p26, int p27, long p28, long p30, long p32, Integer p34, String p35)
    {
        p19.getClass();
        p20.getClass();
        p21.getClass();
        p22.getClass();
        p26.getClass();
        return new com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload(p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p30, p32, p34, p35);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload)) {
                if (this.step == ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).step) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.actionId, ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).actionId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskSubId, ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).taskSubId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellphone, ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).cellphone)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.baiRongRequestId, ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).baiRongRequestId)) {
                                    if (this.isBaiRongSingle == ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).isBaiRongSingle) {
                                        if (this.customerConnected == ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).customerConnected) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.hangUpTypeApi, ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).hangUpTypeApi)) {
                                                if (this.dialogueRounds == ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).dialogueRounds) {
                                                    if (this.startCallTime == ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).startCallTime) {
                                                        if (this.startConnectedTime == ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).startConnectedTime) {
                                                            if (this.callDurationMs == ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).callDurationMs) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.notConnectedReason, ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).notConnectedReason)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.unconnectedRecordPath, ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) p8).unconnectedRecordPath)) {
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

    public final long getCallDurationMs()
    {
        return this.callDurationMs;
    }

    public final String getCellphone()
    {
        return this.cellphone;
    }

    public final boolean getCustomerConnected()
    {
        return this.customerConnected;
    }

    public final int getDialogueRounds()
    {
        return this.dialogueRounds;
    }

    public final String getHangUpTypeApi()
    {
        return this.hangUpTypeApi;
    }

    public final Integer getNotConnectedReason()
    {
        return this.notConnectedReason;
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

    public final String getTaskSubId()
    {
        return this.taskSubId;
    }

    public final String getUnconnectedRecordPath()
    {
        return this.unconnectedRecordPath;
    }

    public int hashCode()
    {
        int v2_2;
        int v0_2 = ax3.b(ax3.b(ax3.b((this.step.hashCode() * 31), 31, this.actionId), 31, this.taskSubId), 31, this.cellphone);
        int v2_1 = this.baiRongRequestId;
        int v3 = 0;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_8;
        int v0_13 = ee.b(ee.b(ee.b(s12.c(this.dialogueRounds, ax3.b(qq0.c(qq0.c(((v0_2 + v2_2) * 31), 31, this.isBaiRongSingle), 31, this.customerConnected), 31, this.hangUpTypeApi), 31), 31, this.startCallTime), 31, this.startConnectedTime), 31, this.callDurationMs);
        int v2_7 = this.notConnectedReason;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_15 = ((v0_13 + v2_8) * 31);
        String v6_1 = this.unconnectedRecordPath;
        if (v6_1 != null) {
            v3 = v6_1.hashCode();
        }
        return (v0_15 + v3);
    }

    public final boolean isBaiRongSingle()
    {
        return this.isBaiRongSingle;
    }

    public String toString()
    {
        String v1_0 = this.step;
        String v2_0 = this.actionId;
        String v3 = this.taskSubId;
        String v4 = this.cellphone;
        String v5 = this.baiRongRequestId;
        boolean v6 = this.isBaiRongSingle;
        boolean v7 = this.customerConnected;
        String v8 = this.hangUpTypeApi;
        int v9 = this.dialogueRounds;
        long v10 = this.startCallTime;
        long v12 = this.startConnectedTime;
        long v16 = this.callDurationMs;
        Integer v14_1 = this.notConnectedReason;
        String v18_1 = this.unconnectedRecordPath;
        StringBuilder v15_1 = new StringBuilder("TaskStatusRetryPayload(step=");
        v15_1.append(v1_0);
        v15_1.append(", actionId=");
        v15_1.append(v2_0);
        v15_1.append(", taskSubId=");
        qq0.x(v15_1, v3, ", cellphone=", v4, ", baiRongRequestId=");
        qq0.y(v15_1, v5, ", isBaiRongSingle=", v6, ", customerConnected=");
        v15_1.append(v7);
        v15_1.append(", hangUpTypeApi=");
        v15_1.append(v8);
        v15_1.append(", dialogueRounds=");
        v15_1.append(v9);
        v15_1.append(", startCallTime=");
        v15_1.append(v10);
        ec4.s(v15_1, ", startConnectedTime=", v12, ", callDurationMs=");
        v15_1.append(v16);
        v15_1.append(", notConnectedReason=");
        v15_1.append(v14_1);
        return ee.l(v15_1, ", unconnectedRecordPath=", v18_1, ")");
    }
}
