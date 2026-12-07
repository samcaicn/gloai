package com.yunke.lib_call.postcall.retry;
public final class AnalyzeRetryPayload extends uk1 {
    private final String baiRongRequestId;
    private final String callActionId;
    private final long dbId;
    private final int direction;
    private final boolean expectPopup;
    private final java.util.List extractFields;
    private final String history;
    private final String phone;
    private final String reportId;
    private final java.util.List scriptIdList;
    private final String simPhone;
    private final com.yunke.lib_call.postcall.ReportStep step;
    private final String taskId;
    private final String taskSubId;

    public AnalyzeRetryPayload(com.yunke.lib_call.postcall.ReportStep p1, String p2, long p3, String p5, String p6, String p7, String p8, String p9, String p10, java.util.List p11, java.util.List p12, boolean p13, int p14, String p15)
    {
        p1.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        p11.getClass();
        p12.getClass();
        p15.getClass();
        this.step = p1;
        this.reportId = p2;
        this.dbId = p3;
        this.phone = p5;
        this.callActionId = p6;
        this.taskId = p7;
        this.taskSubId = p8;
        this.history = p9;
        this.baiRongRequestId = p10;
        this.extractFields = p11;
        this.scriptIdList = p12;
        this.expectPopup = p13;
        this.direction = p14;
        this.simPhone = p15;
        return;
    }

    public synthetic AnalyzeRetryPayload(com.yunke.lib_call.postcall.ReportStep p19, String p20, long p21, String p23, String p24, String p25, String p26, String p27, String p28, java.util.List p29, java.util.List p30, boolean p31, int p32, String p33, int p34, kotlin.jvm.internal.DefaultConstructorMarker p35)
    {
        com.yunke.lib_call.postcall.ReportStep v3;
        if ((p34 & 1) == 0) {
            v3 = p19;
        } else {
            v3 = com.yunke.lib_call.postcall.ReportStep.ANALYZE_WAIT;
        }
        int v16;
        if ((p34 & 4096) == 0) {
            v16 = p32;
        } else {
            v16 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        }
        String v17;
        if ((p34 & 8192) == 0) {
            v17 = p33;
        } else {
            v17 = "";
        }
        this(v3, p20, p21, p23, p24, p25, p26, p27, p28, p29, p30, p31, v16, v17);
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload copy$default(com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload p16, com.yunke.lib_call.postcall.ReportStep p17, String p18, long p19, String p21, String p22, String p23, String p24, String p25, String p26, java.util.List p27, java.util.List p28, boolean p29, int p30, String p31, int p32, Object p33)
    {
        com.yunke.lib_call.postcall.ReportStep v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.step;
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.reportId;
        }
        long v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.dbId;
        }
        String v6_1;
        if ((p32 & 8) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.phone;
        }
        String v7_1;
        if ((p32 & 16) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.callActionId;
        }
        String v8_1;
        if ((p32 & 32) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.taskId;
        }
        String v9_1;
        if ((p32 & 64) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.taskSubId;
        }
        String v10_1;
        if ((p32 & 128) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.history;
        }
        String v11_1;
        if ((p32 & 256) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.baiRongRequestId;
        }
        java.util.List v12_1;
        if ((p32 & 512) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.extractFields;
        }
        java.util.List v13_1;
        if ((p32 & 1024) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.scriptIdList;
        }
        boolean v14_1;
        if ((p32 & 2048) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.expectPopup;
        }
        int v15_1;
        if ((p32 & 4096) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.direction;
        }
        String v32_1;
        if ((p32 & 8192) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.simPhone;
        }
        return p16.copy(v2_1, v3_1, v4_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final com.yunke.lib_call.postcall.ReportStep component1()
    {
        return this.step;
    }

    public final java.util.List component10()
    {
        return this.extractFields;
    }

    public final java.util.List component11()
    {
        return this.scriptIdList;
    }

    public final boolean component12()
    {
        return this.expectPopup;
    }

    public final int component13()
    {
        return this.direction;
    }

    public final String component14()
    {
        return this.simPhone;
    }

    public final String component2()
    {
        return this.reportId;
    }

    public final long component3()
    {
        return this.dbId;
    }

    public final String component4()
    {
        return this.phone;
    }

    public final String component5()
    {
        return this.callActionId;
    }

    public final String component6()
    {
        return this.taskId;
    }

    public final String component7()
    {
        return this.taskSubId;
    }

    public final String component8()
    {
        return this.history;
    }

    public final String component9()
    {
        return this.baiRongRequestId;
    }

    public final com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload copy(com.yunke.lib_call.postcall.ReportStep p17, String p18, long p19, String p21, String p22, String p23, String p24, String p25, String p26, java.util.List p27, java.util.List p28, boolean p29, int p30, String p31)
    {
        p17.getClass();
        p18.getClass();
        p21.getClass();
        p22.getClass();
        p23.getClass();
        p24.getClass();
        p25.getClass();
        p27.getClass();
        p28.getClass();
        p31.getClass();
        return new com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload(p17, p18, p19, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload)) {
                if (this.step == ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).step) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.reportId, ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).reportId)) {
                        if (this.dbId == ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).dbId) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).phone)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callActionId, ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).callActionId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).taskId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskSubId, ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).taskSubId)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.history, ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).history)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.baiRongRequestId, ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).baiRongRequestId)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.extractFields, ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).extractFields)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.scriptIdList, ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).scriptIdList)) {
                                                            if (this.expectPopup == ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).expectPopup) {
                                                                if (this.direction == ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).direction) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.simPhone, ((com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload) p8).simPhone)) {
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

    public final String getBaiRongRequestId()
    {
        return this.baiRongRequestId;
    }

    public final String getCallActionId()
    {
        return this.callActionId;
    }

    public final long getDbId()
    {
        return this.dbId;
    }

    public final int getDirection()
    {
        return this.direction;
    }

    public final boolean getExpectPopup()
    {
        return this.expectPopup;
    }

    public final java.util.List getExtractFields()
    {
        return this.extractFields;
    }

    public final String getHistory()
    {
        return this.history;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getReportId()
    {
        return this.reportId;
    }

    public final java.util.List getScriptIdList()
    {
        return this.scriptIdList;
    }

    public final String getSimPhone()
    {
        return this.simPhone;
    }

    public com.yunke.lib_call.postcall.ReportStep getStep()
    {
        return this.step;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final String getTaskSubId()
    {
        return this.taskSubId;
    }

    public int hashCode()
    {
        int v2_6;
        int v0_7 = ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ee.b(ax3.b((this.step.hashCode() * 31), 31, this.reportId), 31, this.dbId), 31, this.phone), 31, this.callActionId), 31, this.taskId), 31, this.taskSubId), 31, this.history);
        int v2_5 = this.baiRongRequestId;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        return (this.simPhone.hashCode() + s12.c(this.direction, qq0.c(ax3.d(this.scriptIdList, ax3.d(this.extractFields, ((v0_7 + v2_6) * 31), 31), 31), 31, this.expectPopup), 31));
    }

    public String toString()
    {
        String v1_0 = this.step;
        String v2 = this.reportId;
        long v3 = this.dbId;
        String v5 = this.phone;
        String v6 = this.callActionId;
        String v7 = this.taskId;
        String v8 = this.taskSubId;
        String v9 = this.history;
        String v10 = this.baiRongRequestId;
        java.util.List v11 = this.extractFields;
        java.util.List v12 = this.scriptIdList;
        boolean v13 = this.expectPopup;
        int v14 = this.direction;
        String v16_1 = this.simPhone;
        StringBuilder v15_1 = new StringBuilder("AnalyzeRetryPayload(step=");
        v15_1.append(v1_0);
        v15_1.append(", reportId=");
        v15_1.append(v2);
        v15_1.append(", dbId=");
        v15_1.append(v3);
        v15_1.append(", phone=");
        v15_1.append(v5);
        qq0.x(v15_1, ", callActionId=", v6, ", taskId=", v7);
        qq0.x(v15_1, ", taskSubId=", v8, ", history=", v9);
        v15_1.append(", baiRongRequestId=");
        v15_1.append(v10);
        v15_1.append(", extractFields=");
        v15_1.append(v11);
        v15_1.append(", scriptIdList=");
        v15_1.append(v12);
        v15_1.append(", expectPopup=");
        v15_1.append(v13);
        v15_1.append(", direction=");
        v15_1.append(v14);
        v15_1.append(", simPhone=");
        v15_1.append(v16_1);
        v15_1.append(")");
        return v15_1.toString();
    }
}
