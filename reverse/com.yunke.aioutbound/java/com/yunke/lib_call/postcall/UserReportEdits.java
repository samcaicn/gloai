package com.yunke.lib_call.postcall;
public final class UserReportEdits {
    private final long bookingTime;
    private final int customerGroupId;
    private final String intention;
    private final boolean isReceived;
    private final String nextContactTime;
    private final String normalTagJson;
    private final int ordinaryTelephone;
    private final int progress;
    private final String summary;
    private final String taskSubId;
    private final int tipType;

    public UserReportEdits(int p1, String p2, String p3, int p4, String p5, boolean p6, int p7, long p8, int p10, String p11, String p12)
    {
        s12.A(p2, p3, p5, p11, p12);
        this.tipType = p1;
        this.intention = p2;
        this.summary = p3;
        this.progress = p4;
        this.nextContactTime = p5;
        this.isReceived = p6;
        this.customerGroupId = p7;
        this.bookingTime = p8;
        this.ordinaryTelephone = p10;
        this.normalTagJson = p11;
        this.taskSubId = p12;
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.UserReportEdits copy$default(com.yunke.lib_call.postcall.UserReportEdits p0, int p1, String p2, String p3, int p4, String p5, boolean p6, int p7, long p8, int p10, String p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.tipType;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.intention;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.summary;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.progress;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.nextContactTime;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.isReceived;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.customerGroupId;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.bookingTime;
        }
        if ((p13 & 256) != 0) {
            p10 = p0.ordinaryTelephone;
        }
        if ((p13 & 512) != 0) {
            p11 = p0.normalTagJson;
        }
        if ((p13 & 1024) != 0) {
            p12 = p0.taskSubId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p10, p11, p12);
    }

    public final int component1()
    {
        return this.tipType;
    }

    public final String component10()
    {
        return this.normalTagJson;
    }

    public final String component11()
    {
        return this.taskSubId;
    }

    public final String component2()
    {
        return this.intention;
    }

    public final String component3()
    {
        return this.summary;
    }

    public final int component4()
    {
        return this.progress;
    }

    public final String component5()
    {
        return this.nextContactTime;
    }

    public final boolean component6()
    {
        return this.isReceived;
    }

    public final int component7()
    {
        return this.customerGroupId;
    }

    public final long component8()
    {
        return this.bookingTime;
    }

    public final int component9()
    {
        return this.ordinaryTelephone;
    }

    public final com.yunke.lib_call.postcall.UserReportEdits copy(int p1, String p2, String p3, int p4, String p5, boolean p6, int p7, long p8, int p10, String p11, String p12)
    {
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p11.getClass();
        p12.getClass();
        return new com.yunke.lib_call.postcall.UserReportEdits(p1, p2, p3, p4, p5, p6, p7, p8, p10, p11, p12);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_call.postcall.UserReportEdits)) {
                if (this.tipType == ((com.yunke.lib_call.postcall.UserReportEdits) p8).tipType) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.intention, ((com.yunke.lib_call.postcall.UserReportEdits) p8).intention)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.summary, ((com.yunke.lib_call.postcall.UserReportEdits) p8).summary)) {
                            if (this.progress == ((com.yunke.lib_call.postcall.UserReportEdits) p8).progress) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.nextContactTime, ((com.yunke.lib_call.postcall.UserReportEdits) p8).nextContactTime)) {
                                    if (this.isReceived == ((com.yunke.lib_call.postcall.UserReportEdits) p8).isReceived) {
                                        if (this.customerGroupId == ((com.yunke.lib_call.postcall.UserReportEdits) p8).customerGroupId) {
                                            if (this.bookingTime == ((com.yunke.lib_call.postcall.UserReportEdits) p8).bookingTime) {
                                                if (this.ordinaryTelephone == ((com.yunke.lib_call.postcall.UserReportEdits) p8).ordinaryTelephone) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.normalTagJson, ((com.yunke.lib_call.postcall.UserReportEdits) p8).normalTagJson)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskSubId, ((com.yunke.lib_call.postcall.UserReportEdits) p8).taskSubId)) {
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
            return 1;
        }
    }

    public final long getBookingTime()
    {
        return this.bookingTime;
    }

    public final int getCustomerGroupId()
    {
        return this.customerGroupId;
    }

    public final String getIntention()
    {
        return this.intention;
    }

    public final String getNextContactTime()
    {
        return this.nextContactTime;
    }

    public final String getNormalTagJson()
    {
        return this.normalTagJson;
    }

    public final int getOrdinaryTelephone()
    {
        return this.ordinaryTelephone;
    }

    public final int getProgress()
    {
        return this.progress;
    }

    public final String getSummary()
    {
        return this.summary;
    }

    public final String getTaskSubId()
    {
        return this.taskSubId;
    }

    public final int getTipType()
    {
        return this.tipType;
    }

    public int hashCode()
    {
        return (this.taskSubId.hashCode() + ax3.b(s12.c(this.ordinaryTelephone, ee.b(s12.c(this.customerGroupId, qq0.c(ax3.b(s12.c(this.progress, ax3.b(ax3.b((Integer.hashCode(this.tipType) * 31), 31, this.intention), 31, this.summary), 31), 31, this.nextContactTime), 31, this.isReceived), 31), 31, this.bookingTime), 31), 31, this.normalTagJson));
    }

    public final boolean isReceived()
    {
        return this.isReceived;
    }

    public String toString()
    {
        String v2_0 = this.summary;
        int v3 = this.progress;
        String v4 = this.nextContactTime;
        boolean v5 = this.isReceived;
        int v6 = this.customerGroupId;
        long v7 = this.bookingTime;
        int v9 = this.ordinaryTelephone;
        String v10 = this.normalTagJson;
        String v14_1 = this.taskSubId;
        StringBuilder v0_1 = ax3.t("UserReportEdits(tipType=", this.tipType, ", intention=", this.intention, ", summary=");
        qq0.v(v0_1, v2_0, ", progress=", v3, ", nextContactTime=");
        qq0.y(v0_1, v4, ", isReceived=", v5, ", customerGroupId=");
        v0_1.append(v6);
        v0_1.append(", bookingTime=");
        v0_1.append(v7);
        v0_1.append(", ordinaryTelephone=");
        v0_1.append(v9);
        v0_1.append(", normalTagJson=");
        v0_1.append(v10);
        return ee.l(v0_1, ", taskSubId=", v14_1, ")");
    }
}
