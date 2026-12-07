package com.yunke.module_api.bean;
public final class RiskNumberPushPayload implements java.io.Serializable {
    private final String callActionId;
    private final String callNumber;
    private final long callSeconds;
    private final String recordFile;
    private final String simPhone;
    private final long start;

    public RiskNumberPushPayload(String p1, String p2, long p3, String p5, String p6, long p7)
    {
        ax3.A(p1, p2, p5, p6);
        this.callActionId = p1;
        this.recordFile = p2;
        this.start = p3;
        this.simPhone = p5;
        this.callNumber = p6;
        this.callSeconds = p7;
        return;
    }

    public static synthetic com.yunke.module_api.bean.RiskNumberPushPayload copy$default(com.yunke.module_api.bean.RiskNumberPushPayload p0, String p1, String p2, long p3, String p5, String p6, long p7, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.callActionId;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.recordFile;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.start;
        }
        if ((p9 & 8) != 0) {
            p5 = p0.simPhone;
        }
        if ((p9 & 16) != 0) {
            p6 = p0.callNumber;
        }
        if ((p9 & 32) != 0) {
            p7 = p0.callSeconds;
        }
        return p0.copy(p1, p2, p3, p5, p6, p7);
    }

    public final String component1()
    {
        return this.callActionId;
    }

    public final String component2()
    {
        return this.recordFile;
    }

    public final long component3()
    {
        return this.start;
    }

    public final String component4()
    {
        return this.simPhone;
    }

    public final String component5()
    {
        return this.callNumber;
    }

    public final long component6()
    {
        return this.callSeconds;
    }

    public final com.yunke.module_api.bean.RiskNumberPushPayload copy(String p1, String p2, long p3, String p5, String p6, long p7)
    {
        p1.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        return new com.yunke.module_api.bean.RiskNumberPushPayload(p1, p2, p3, p5, p6, p7);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.RiskNumberPushPayload)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callActionId, ((com.yunke.module_api.bean.RiskNumberPushPayload) p8).callActionId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordFile, ((com.yunke.module_api.bean.RiskNumberPushPayload) p8).recordFile)) {
                        if (this.start == ((com.yunke.module_api.bean.RiskNumberPushPayload) p8).start) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.simPhone, ((com.yunke.module_api.bean.RiskNumberPushPayload) p8).simPhone)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callNumber, ((com.yunke.module_api.bean.RiskNumberPushPayload) p8).callNumber)) {
                                    if (this.callSeconds == ((com.yunke.module_api.bean.RiskNumberPushPayload) p8).callSeconds) {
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

    public final String getCallActionId()
    {
        return this.callActionId;
    }

    public final String getCallNumber()
    {
        return this.callNumber;
    }

    public final long getCallSeconds()
    {
        return this.callSeconds;
    }

    public final String getRecordFile()
    {
        return this.recordFile;
    }

    public final String getSimPhone()
    {
        return this.simPhone;
    }

    public final long getStart()
    {
        return this.start;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.callSeconds) + ax3.b(ax3.b(ee.b(ax3.b((this.callActionId.hashCode() * 31), 31, this.recordFile), 31, this.start), 31, this.simPhone), 31, this.callNumber));
    }

    public String toString()
    {
        long v2 = this.start;
        String v4 = this.simPhone;
        String v5 = this.callNumber;
        long v6 = this.callSeconds;
        String v10_1 = qq0.m("RiskNumberPushPayload(callActionId=", this.callActionId, ", recordFile=", this.recordFile, ", start=");
        v10_1.append(v2);
        v10_1.append(", simPhone=");
        v10_1.append(v4);
        ec4.u(v10_1, ", callNumber=", v5, ", callSeconds=");
        return ax3.q(v10_1, v6, ")");
    }
}
