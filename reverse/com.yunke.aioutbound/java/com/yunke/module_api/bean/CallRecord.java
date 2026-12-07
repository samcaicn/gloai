package com.yunke.module_api.bean;
public final class CallRecord implements java.io.Serializable {
    private final String callNumber;
    private final int callSeconds;
    private final String createdTime;
    private final int incomingCall;
    private final String recordFile;

    public CallRecord(String p1, int p2, String p3, String p4, int p5)
    {
        this.recordFile = p1;
        this.callSeconds = p2;
        this.createdTime = p3;
        this.callNumber = p4;
        this.incomingCall = p5;
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallRecord copy$default(com.yunke.module_api.bean.CallRecord p0, String p1, int p2, String p3, String p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.recordFile;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.callSeconds;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.createdTime;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.callNumber;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.incomingCall;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.recordFile;
    }

    public final int component2()
    {
        return this.callSeconds;
    }

    public final String component3()
    {
        return this.createdTime;
    }

    public final String component4()
    {
        return this.callNumber;
    }

    public final int component5()
    {
        return this.incomingCall;
    }

    public final com.yunke.module_api.bean.CallRecord copy(String p1, int p2, String p3, String p4, int p5)
    {
        return new com.yunke.module_api.bean.CallRecord(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CallRecord)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordFile, ((com.yunke.module_api.bean.CallRecord) p5).recordFile)) {
                    if (this.callSeconds == ((com.yunke.module_api.bean.CallRecord) p5).callSeconds) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createdTime, ((com.yunke.module_api.bean.CallRecord) p5).createdTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.callNumber, ((com.yunke.module_api.bean.CallRecord) p5).callNumber)) {
                                if (this.incomingCall == ((com.yunke.module_api.bean.CallRecord) p5).incomingCall) {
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
            return 1;
        }
    }

    public final String getCallNumber()
    {
        return this.callNumber;
    }

    public final int getCallSeconds()
    {
        return this.callSeconds;
    }

    public final String getCreatedTime()
    {
        return this.createdTime;
    }

    public final int getIncomingCall()
    {
        return this.incomingCall;
    }

    public final String getRecordFile()
    {
        return this.recordFile;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.recordFile;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        String v3_1;
        int v0_1 = s12.c(this.callSeconds, (v0_6 * 31), 31);
        String v3_0 = this.createdTime;
        if (v3_0 != null) {
            v3_1 = v3_0.hashCode();
        } else {
            v3_1 = 0;
        }
        int v0_3 = ((v0_1 + v3_1) * 31);
        String v3_2 = this.callNumber;
        if (v3_2 != null) {
            v1 = v3_2.hashCode();
        }
        return (Integer.hashCode(this.incomingCall) + ((v0_3 + v1) * 31));
    }

    public String toString()
    {
        String v2 = this.createdTime;
        String v3 = this.callNumber;
        String v7_2 = this.incomingCall;
        StringBuilder v0_1 = ec4.h("CallRecord(recordFile=", this.callSeconds, this.recordFile, ", callSeconds=", ", createdTime=");
        qq0.x(v0_1, v2, ", callNumber=", v3, ", incomingCall=");
        return ee.j(v0_1, v7_2, ")");
    }
}
