package com.yunke.module_db.bean;
public final class ReportStepRetryRecord {
    private final String callActionId;
    private final long createTime;
    private final long id;
    private final String lastError;
    private final String payload;
    private final String reportId;
    private final int retryCount;
    private final int status;
    private final String step;
    private final long updateTime;

    public ReportStepRetryRecord()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public ReportStepRetryRecord(long p1, String p3, String p4, String p5, int p6, int p7, String p8, String p9, long p10, long p12)
    {
        s12.A(p3, p4, p5, p8, p9);
        this.id = p1;
        this.reportId = p3;
        this.callActionId = p4;
        this.step = p5;
        this.status = p6;
        this.retryCount = p7;
        this.payload = p8;
        this.lastError = p9;
        this.createTime = p10;
        this.updateTime = p12;
        return;
    }

    public synthetic ReportStepRetryRecord(long p15, String p17, String p18, String p19, int p20, int p21, String p22, String p23, long p24, long p26, int p28, kotlin.jvm.internal.DefaultConstructorMarker p29)
    {
        long v4;
        if ((p28 & 1) == 0) {
            v4 = p15;
        } else {
            v4 = 0;
        }
        String v1_1;
        String v6 = "";
        if ((p28 & 2) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = "";
        }
        String v7_1;
        if ((p28 & 4) == 0) {
            v7_1 = p18;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p28 & 8) == 0) {
            v8_1 = p19;
        } else {
            v8_1 = "";
        }
        int v9_1;
        int v10 = 0;
        if ((p28 & 16) == 0) {
            v9_1 = p20;
        } else {
            v9_1 = 0;
        }
        if ((p28 & 32) == 0) {
            v10 = p21;
        }
        String v11_2;
        if ((p28 & 64) == 0) {
            v11_2 = p22;
        } else {
            v11_2 = "";
        }
        if ((p28 & 128) == 0) {
            v6 = p23;
        }
        long v12_2;
        if ((p28 & 256) == 0) {
            v12_2 = p24;
        } else {
            v12_2 = 0;
        }
        long v27;
        if ((p28 & 512) == 0) {
            v27 = p26;
        } else {
            v27 = 0;
        }
        this(v4, v1_1, v7_1, v8_1, v9_1, v10, v11_2, v6, v12_2, v27);
        return;
    }

    public static synthetic com.yunke.module_db.bean.ReportStepRetryRecord copy$default(com.yunke.module_db.bean.ReportStepRetryRecord p14, long p15, String p17, String p18, String p19, int p20, int p21, String p22, String p23, long p24, long p26, int p28, Object p29)
    {
        long v1_1;
        if ((p28 & 1) == 0) {
            v1_1 = p15;
        } else {
            v1_1 = p14.id;
        }
        String v3_1;
        if ((p28 & 2) == 0) {
            v3_1 = p17;
        } else {
            v3_1 = p14.reportId;
        }
        String v4_0;
        if ((p28 & 4) == 0) {
            v4_0 = p18;
        } else {
            v4_0 = p14.callActionId;
        }
        String v5_1;
        if ((p28 & 8) == 0) {
            v5_1 = p19;
        } else {
            v5_1 = p14.step;
        }
        int v6_1;
        if ((p28 & 16) == 0) {
            v6_1 = p20;
        } else {
            v6_1 = p14.status;
        }
        int v7_1;
        if ((p28 & 32) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = p14.retryCount;
        }
        String v8_1;
        if ((p28 & 64) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = p14.payload;
        }
        String v9_1;
        if ((p28 & 128) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = p14.lastError;
        }
        long v10_1;
        if ((p28 & 256) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = p14.createTime;
        }
        long v27;
        if ((p28 & 512) == 0) {
            v27 = p26;
        } else {
            v27 = p14.updateTime;
        }
        return p14.copy(v1_1, v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v27);
    }

    public final long component1()
    {
        return this.id;
    }

    public final long component10()
    {
        return this.updateTime;
    }

    public final String component2()
    {
        return this.reportId;
    }

    public final String component3()
    {
        return this.callActionId;
    }

    public final String component4()
    {
        return this.step;
    }

    public final int component5()
    {
        return this.status;
    }

    public final int component6()
    {
        return this.retryCount;
    }

    public final String component7()
    {
        return this.payload;
    }

    public final String component8()
    {
        return this.lastError;
    }

    public final long component9()
    {
        return this.createTime;
    }

    public final com.yunke.module_db.bean.ReportStepRetryRecord copy(long p1, String p3, String p4, String p5, int p6, int p7, String p8, String p9, long p10, long p12)
    {
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p8.getClass();
        p9.getClass();
        return new com.yunke.module_db.bean.ReportStepRetryRecord(p1, p3, p4, p5, p6, p7, p8, p9, p10, p12);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_db.bean.ReportStepRetryRecord)) {
                if (this.id == ((com.yunke.module_db.bean.ReportStepRetryRecord) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.reportId, ((com.yunke.module_db.bean.ReportStepRetryRecord) p8).reportId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callActionId, ((com.yunke.module_db.bean.ReportStepRetryRecord) p8).callActionId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.step, ((com.yunke.module_db.bean.ReportStepRetryRecord) p8).step)) {
                                if (this.status == ((com.yunke.module_db.bean.ReportStepRetryRecord) p8).status) {
                                    if (this.retryCount == ((com.yunke.module_db.bean.ReportStepRetryRecord) p8).retryCount) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.payload, ((com.yunke.module_db.bean.ReportStepRetryRecord) p8).payload)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastError, ((com.yunke.module_db.bean.ReportStepRetryRecord) p8).lastError)) {
                                                if (this.createTime == ((com.yunke.module_db.bean.ReportStepRetryRecord) p8).createTime) {
                                                    if (this.updateTime == ((com.yunke.module_db.bean.ReportStepRetryRecord) p8).updateTime) {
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
            return 1;
        }
    }

    public final String getCallActionId()
    {
        return this.callActionId;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getLastError()
    {
        return this.lastError;
    }

    public final String getPayload()
    {
        return this.payload;
    }

    public final String getReportId()
    {
        return this.reportId;
    }

    public final int getRetryCount()
    {
        return this.retryCount;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final String getStep()
    {
        return this.step;
    }

    public final long getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.updateTime) + ee.b(ax3.b(ax3.b(s12.c(this.retryCount, s12.c(this.status, ax3.b(ax3.b(ax3.b((Long.hashCode(this.id) * 31), 31, this.reportId), 31, this.callActionId), 31, this.step), 31), 31), 31, this.payload), 31, this.lastError), 31, this.createTime));
    }

    public String toString()
    {
        String v3 = this.callActionId;
        String v4 = this.step;
        int v5 = this.status;
        int v6 = this.retryCount;
        String v7 = this.payload;
        String v8 = this.lastError;
        long v9 = this.createTime;
        long v11 = this.updateTime;
        String v14_2 = s12.n(this.id, "ReportStepRetryRecord(id=", ", reportId=", this.reportId);
        qq0.x(v14_2, ", callActionId=", v3, ", step=", v4);
        v14_2.append(", status=");
        v14_2.append(v5);
        v14_2.append(", retryCount=");
        v14_2.append(v6);
        qq0.x(v14_2, ", payload=", v7, ", lastError=", v8);
        ec4.s(v14_2, ", createTime=", v9, ", updateTime=");
        return ax3.q(v14_2, v11, ")");
    }
}
