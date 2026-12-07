package com.yunke.module_api.bean;
public final class UploadCallRecordBean implements java.io.Serializable {
    private final String callActionId;
    private final String callNumber;
    private final long callSeconds;
    private final long createdTime;
    private final int incomingCall;
    private final String planCustomerName;
    private final int recordFrom;
    private final String simNumber;
    private final String simPhone;
    private final long start;
    private final long startCallTime;
    private final String taskId;

    public UploadCallRecordBean(String p2, String p3, long p4, long p6, int p8, String p9, String p10, long p11, long p13, int p15, String p16, String p17)
    {
        s12.A(p2, p3, p9, p10, p16);
        this.callActionId = p2;
        this.callNumber = p3;
        this.callSeconds = p4;
        this.createdTime = p6;
        this.recordFrom = p8;
        this.simNumber = p9;
        this.simPhone = p10;
        this.start = p11;
        this.startCallTime = p13;
        this.incomingCall = p15;
        this.planCustomerName = p16;
        this.taskId = p17;
        return;
    }

    public synthetic UploadCallRecordBean(String p20, String p21, long p22, long p24, int p26, String p27, String p28, long p29, long p31, int p33, String p34, String p35, int p36, kotlin.jvm.internal.DefaultConstructorMarker p37)
    {
        int v9;
        if ((p36 & 16) == 0) {
            v9 = p26;
        } else {
            v9 = 6;
        }
        String v18;
        if ((p36 & 2048) == 0) {
            v18 = p35;
        } else {
            v18 = 0;
        }
        this(p20, p21, p22, p24, v9, p27, p28, p29, p31, p33, p34, v18);
        return;
    }

    public static synthetic com.yunke.module_api.bean.UploadCallRecordBean copy$default(com.yunke.module_api.bean.UploadCallRecordBean p16, String p17, String p18, long p19, long p21, int p23, String p24, String p25, long p26, long p28, int p30, String p31, String p32, int p33, Object p34)
    {
        String v2_1;
        if ((p33 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.callActionId;
        }
        String v3_1;
        if ((p33 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.callNumber;
        }
        long v4_1;
        if ((p33 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.callSeconds;
        }
        long v6_1;
        if ((p33 & 8) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.createdTime;
        }
        int v8_1;
        if ((p33 & 16) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.recordFrom;
        }
        String v9_1;
        if ((p33 & 32) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.simNumber;
        }
        String v10_1;
        if ((p33 & 64) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.simPhone;
        }
        long v11_1;
        if ((p33 & 128) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.start;
        }
        long v13_1;
        if ((p33 & 256) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.startCallTime;
        }
        int v15_1;
        if ((p33 & 512) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.incomingCall;
        }
        String v2_3;
        if ((p33 & 1024) == 0) {
            v2_3 = p31;
        } else {
            v2_3 = p16.planCustomerName;
        }
        String v33_1;
        if ((p33 & 2048) == 0) {
            v33_1 = p32;
        } else {
            v33_1 = p16.taskId;
        }
        return p16.copy(v2_1, v3_1, v4_1, v6_1, v8_1, v9_1, v10_1, v11_1, v13_1, v15_1, v2_3, v33_1);
    }

    public final String component1()
    {
        return this.callActionId;
    }

    public final int component10()
    {
        return this.incomingCall;
    }

    public final String component11()
    {
        return this.planCustomerName;
    }

    public final String component12()
    {
        return this.taskId;
    }

    public final String component2()
    {
        return this.callNumber;
    }

    public final long component3()
    {
        return this.callSeconds;
    }

    public final long component4()
    {
        return this.createdTime;
    }

    public final int component5()
    {
        return this.recordFrom;
    }

    public final String component6()
    {
        return this.simNumber;
    }

    public final String component7()
    {
        return this.simPhone;
    }

    public final long component8()
    {
        return this.start;
    }

    public final long component9()
    {
        return this.startCallTime;
    }

    public final com.yunke.module_api.bean.UploadCallRecordBean copy(String p18, String p19, long p20, long p22, int p24, String p25, String p26, long p27, long p29, int p31, String p32, String p33)
    {
        p18.getClass();
        p19.getClass();
        p25.getClass();
        p26.getClass();
        p32.getClass();
        return new com.yunke.module_api.bean.UploadCallRecordBean(p18, p19, p20, p22, p24, p25, p26, p27, p29, p31, p32, p33);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.UploadCallRecordBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callActionId, ((com.yunke.module_api.bean.UploadCallRecordBean) p8).callActionId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.callNumber, ((com.yunke.module_api.bean.UploadCallRecordBean) p8).callNumber)) {
                        if (this.callSeconds == ((com.yunke.module_api.bean.UploadCallRecordBean) p8).callSeconds) {
                            if (this.createdTime == ((com.yunke.module_api.bean.UploadCallRecordBean) p8).createdTime) {
                                if (this.recordFrom == ((com.yunke.module_api.bean.UploadCallRecordBean) p8).recordFrom) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.simNumber, ((com.yunke.module_api.bean.UploadCallRecordBean) p8).simNumber)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.simPhone, ((com.yunke.module_api.bean.UploadCallRecordBean) p8).simPhone)) {
                                            if (this.start == ((com.yunke.module_api.bean.UploadCallRecordBean) p8).start) {
                                                if (this.startCallTime == ((com.yunke.module_api.bean.UploadCallRecordBean) p8).startCallTime) {
                                                    if (this.incomingCall == ((com.yunke.module_api.bean.UploadCallRecordBean) p8).incomingCall) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.planCustomerName, ((com.yunke.module_api.bean.UploadCallRecordBean) p8).planCustomerName)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.module_api.bean.UploadCallRecordBean) p8).taskId)) {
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

    public final long getCreatedTime()
    {
        return this.createdTime;
    }

    public final int getIncomingCall()
    {
        return this.incomingCall;
    }

    public final String getPlanCustomerName()
    {
        return this.planCustomerName;
    }

    public final int getRecordFrom()
    {
        return this.recordFrom;
    }

    public final String getSimNumber()
    {
        return this.simNumber;
    }

    public final String getSimPhone()
    {
        return this.simPhone;
    }

    public final long getStart()
    {
        return this.start;
    }

    public final long getStartCallTime()
    {
        return this.startCallTime;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public int hashCode()
    {
        int v4_2;
        int v0_10 = ax3.b(s12.c(this.incomingCall, ee.b(ee.b(ax3.b(ax3.b(s12.c(this.recordFrom, ee.b(ee.b(ax3.b((this.callActionId.hashCode() * 31), 31, this.callNumber), 31, this.callSeconds), 31, this.createdTime), 31), 31, this.simNumber), 31, this.simPhone), 31, this.start), 31, this.startCallTime), 31), 31, this.planCustomerName);
        int v4_1 = this.taskId;
        if (v4_1 != 0) {
            v4_2 = v4_1.hashCode();
        } else {
            v4_2 = 0;
        }
        return (v0_10 + v4_2);
    }

    public String toString()
    {
        int v3_0 = this.callSeconds;
        long v5 = this.createdTime;
        int v7 = this.recordFrom;
        String v8 = this.simNumber;
        String v9 = this.simPhone;
        long v10 = this.start;
        long v12 = this.startCallTime;
        String v18_1 = this.taskId;
        int v16 = this.incomingCall;
        String v17 = this.planCustomerName;
        String v0_3 = qq0.m("UploadCallRecordBean(callActionId=", this.callActionId, ", callNumber=", this.callNumber, ", callSeconds=");
        v0_3.append(v3_0);
        ec4.s(v0_3, ", createdTime=", v5, ", recordFrom=");
        qq0.t(v0_3, v7, ", simNumber=", v8, ", simPhone=");
        v0_3.append(v9);
        v0_3.append(", start=");
        v0_3.append(v10);
        ec4.s(v0_3, ", startCallTime=", v12, ", incomingCall=");
        qq0.t(v0_3, v16, ", planCustomerName=", v17, ", taskId=");
        return ee.k(v0_3, v18_1, ")");
    }
}
