package com.yunke.lib_call.postcall;
public final class ReportSessionState {
    private final boolean analyzeAttached;
    private final boolean assistantNotified;
    private final String callActionId;
    private final long dbId;
    private final String lastError;
    private final String recordUrl;
    private final String reportId;
    private final boolean resultSubmitted;
    private final java.util.Map steps;

    public ReportSessionState(String p1, long p2, String p4, String p5, java.util.Map p6, boolean p7, boolean p8, boolean p9, String p10)
    {
        p1.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        this.reportId = p1;
        this.dbId = p2;
        this.callActionId = p4;
        this.recordUrl = p5;
        this.steps = p6;
        this.analyzeAttached = p7;
        this.resultSubmitted = p8;
        this.assistantNotified = p9;
        this.lastError = p10;
        return;
    }

    public synthetic ReportSessionState(String p11, long p12, String p14, String p15, java.util.Map p16, boolean p17, boolean p18, boolean p19, String p20, int p21, kotlin.jvm.internal.DefaultConstructorMarker p22)
    {
        long v1_1;
        if ((p21 & 2) == 0) {
            v1_1 = p12;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        String v4 = "";
        if ((p21 & 4) == 0) {
            v3_1 = p14;
        } else {
            v3_1 = "";
        }
        if ((p21 & 8) == 0) {
            v4 = p15;
        }
        java.util.Map v5_2;
        if ((p21 & 16) == 0) {
            v5_2 = p16;
        } else {
            v5_2 = kotlin.collections.MapsKt.emptyMap();
        }
        boolean v6_1;
        boolean v7 = 0;
        if ((p21 & 32) == 0) {
            v6_1 = p17;
        } else {
            v6_1 = 0;
        }
        boolean v8_1;
        if ((p21 & 64) == 0) {
            v8_1 = p18;
        } else {
            v8_1 = 0;
        }
        if ((p21 & 128) == 0) {
            v7 = p19;
        }
        if ((p21 & 256) == 0) {
            p22 = p20;
        } else {
            p22 = 0;
        }
        this(p11, v1_1, v3_1, v4, v5_2, v6_1, v8_1, v7, p22);
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.ReportSessionState copy$default(com.yunke.lib_call.postcall.ReportSessionState p0, String p1, long p2, String p4, String p5, java.util.Map p6, boolean p7, boolean p8, boolean p9, String p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.reportId;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.dbId;
        }
        if ((p11 & 4) != 0) {
            p4 = p0.callActionId;
        }
        if ((p11 & 8) != 0) {
            p5 = p0.recordUrl;
        }
        if ((p11 & 16) != 0) {
            p6 = p0.steps;
        }
        if ((p11 & 32) != 0) {
            p7 = p0.analyzeAttached;
        }
        if ((p11 & 64) != 0) {
            p8 = p0.resultSubmitted;
        }
        if ((p11 & 128) != 0) {
            p9 = p0.assistantNotified;
        }
        if ((p11 & 256) != 0) {
            p10 = p0.lastError;
        }
        return p0.copy(p1, p2, p4, p5, p6, p7, p8, p9, p10);
    }

    public final String component1()
    {
        return this.reportId;
    }

    public final long component2()
    {
        return this.dbId;
    }

    public final String component3()
    {
        return this.callActionId;
    }

    public final String component4()
    {
        return this.recordUrl;
    }

    public final java.util.Map component5()
    {
        return this.steps;
    }

    public final boolean component6()
    {
        return this.analyzeAttached;
    }

    public final boolean component7()
    {
        return this.resultSubmitted;
    }

    public final boolean component8()
    {
        return this.assistantNotified;
    }

    public final String component9()
    {
        return this.lastError;
    }

    public final com.yunke.lib_call.postcall.ReportSessionState copy(String p1, long p2, String p4, String p5, java.util.Map p6, boolean p7, boolean p8, boolean p9, String p10)
    {
        p1.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        return new com.yunke.lib_call.postcall.ReportSessionState(p1, p2, p4, p5, p6, p7, p8, p9, p10);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_call.postcall.ReportSessionState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.reportId, ((com.yunke.lib_call.postcall.ReportSessionState) p8).reportId)) {
                    if (this.dbId == ((com.yunke.lib_call.postcall.ReportSessionState) p8).dbId) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callActionId, ((com.yunke.lib_call.postcall.ReportSessionState) p8).callActionId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordUrl, ((com.yunke.lib_call.postcall.ReportSessionState) p8).recordUrl)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.steps, ((com.yunke.lib_call.postcall.ReportSessionState) p8).steps)) {
                                    if (this.analyzeAttached == ((com.yunke.lib_call.postcall.ReportSessionState) p8).analyzeAttached) {
                                        if (this.resultSubmitted == ((com.yunke.lib_call.postcall.ReportSessionState) p8).resultSubmitted) {
                                            if (this.assistantNotified == ((com.yunke.lib_call.postcall.ReportSessionState) p8).assistantNotified) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastError, ((com.yunke.lib_call.postcall.ReportSessionState) p8).lastError)) {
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

    public final boolean getAnalyzeAttached()
    {
        return this.analyzeAttached;
    }

    public final boolean getAssistantNotified()
    {
        return this.assistantNotified;
    }

    public final String getCallActionId()
    {
        return this.callActionId;
    }

    public final long getDbId()
    {
        return this.dbId;
    }

    public final String getLastError()
    {
        return this.lastError;
    }

    public final String getRecordUrl()
    {
        return this.recordUrl;
    }

    public final String getReportId()
    {
        return this.reportId;
    }

    public final boolean getResultSubmitted()
    {
        return this.resultSubmitted;
    }

    public final java.util.Map getSteps()
    {
        return this.steps;
    }

    public int hashCode()
    {
        int v4_2;
        int v0_7 = qq0.c(qq0.c(qq0.c(((this.steps.hashCode() + ax3.b(ax3.b(ee.b((this.reportId.hashCode() * 31), 31, this.dbId), 31, this.callActionId), 31, this.recordUrl)) * int v1), 31, this.analyzeAttached), 31, this.resultSubmitted), 31, this.assistantNotified);
        int v4_1 = this.lastError;
        if (v4_1 != 0) {
            v4_2 = v4_1.hashCode();
        } else {
            v4_2 = 0;
        }
        return (v0_7 + v4_2);
    }

    public String toString()
    {
        String v3 = this.callActionId;
        String v4 = this.recordUrl;
        java.util.Map v5 = this.steps;
        boolean v6 = this.analyzeAttached;
        boolean v7 = this.resultSubmitted;
        boolean v8 = this.assistantNotified;
        String v11_2 = this.lastError;
        StringBuilder v0_1 = ec4.g(this.dbId, "ReportSessionState(reportId=", this.reportId, ", dbId=");
        qq0.x(v0_1, ", callActionId=", v3, ", recordUrl=", v4);
        v0_1.append(", steps=");
        v0_1.append(v5);
        v0_1.append(", analyzeAttached=");
        v0_1.append(v6);
        v0_1.append(", resultSubmitted=");
        v0_1.append(v7);
        v0_1.append(", assistantNotified=");
        v0_1.append(v8);
        return ee.l(v0_1, ", lastError=", v11_2, ")");
    }
}
