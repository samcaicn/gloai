package com.yunke.lib_call.postcall;
public final class AnalyzeResultAttach {
    private final String groupId;
    private final String intention;
    private final String nextContactTime;
    private final String normalTagJson;
    private final String planCustomerGroupId;
    private final int progress;
    private final String summary;
    private final int tipType;
    private final String wechatNumber;

    public AnalyzeResultAttach(int p1, String p2, String p3, int p4, String p5, String p6, String p7, String p8, String p9)
    {
        s12.A(p2, p3, p5, p6, p7);
        p8.getClass();
        p9.getClass();
        this.tipType = p1;
        this.intention = p2;
        this.summary = p3;
        this.progress = p4;
        this.nextContactTime = p5;
        this.wechatNumber = p6;
        this.groupId = p7;
        this.planCustomerGroupId = p8;
        this.normalTagJson = p9;
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.AnalyzeResultAttach copy$default(com.yunke.lib_call.postcall.AnalyzeResultAttach p0, int p1, String p2, String p3, int p4, String p5, String p6, String p7, String p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.tipType;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.intention;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.summary;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.progress;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.nextContactTime;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.wechatNumber;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.groupId;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.planCustomerGroupId;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.normalTagJson;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final int component1()
    {
        return this.tipType;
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

    public final String component6()
    {
        return this.wechatNumber;
    }

    public final String component7()
    {
        return this.groupId;
    }

    public final String component8()
    {
        return this.planCustomerGroupId;
    }

    public final String component9()
    {
        return this.normalTagJson;
    }

    public final com.yunke.lib_call.postcall.AnalyzeResultAttach copy(int p1, String p2, String p3, int p4, String p5, String p6, String p7, String p8, String p9)
    {
        s12.A(p2, p3, p5, p6, p7);
        p8.getClass();
        p9.getClass();
        return new com.yunke.lib_call.postcall.AnalyzeResultAttach(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.postcall.AnalyzeResultAttach)) {
                if (this.tipType == ((com.yunke.lib_call.postcall.AnalyzeResultAttach) p5).tipType) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.intention, ((com.yunke.lib_call.postcall.AnalyzeResultAttach) p5).intention)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.summary, ((com.yunke.lib_call.postcall.AnalyzeResultAttach) p5).summary)) {
                            if (this.progress == ((com.yunke.lib_call.postcall.AnalyzeResultAttach) p5).progress) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.nextContactTime, ((com.yunke.lib_call.postcall.AnalyzeResultAttach) p5).nextContactTime)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatNumber, ((com.yunke.lib_call.postcall.AnalyzeResultAttach) p5).wechatNumber)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.lib_call.postcall.AnalyzeResultAttach) p5).groupId)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.planCustomerGroupId, ((com.yunke.lib_call.postcall.AnalyzeResultAttach) p5).planCustomerGroupId)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.normalTagJson, ((com.yunke.lib_call.postcall.AnalyzeResultAttach) p5).normalTagJson)) {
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

    public final String getGroupId()
    {
        return this.groupId;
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

    public final String getPlanCustomerGroupId()
    {
        return this.planCustomerGroupId;
    }

    public final int getProgress()
    {
        return this.progress;
    }

    public final String getSummary()
    {
        return this.summary;
    }

    public final int getTipType()
    {
        return this.tipType;
    }

    public final String getWechatNumber()
    {
        return this.wechatNumber;
    }

    public int hashCode()
    {
        return (this.normalTagJson.hashCode() + ax3.b(ax3.b(ax3.b(ax3.b(s12.c(this.progress, ax3.b(ax3.b((Integer.hashCode(this.tipType) * 31), 31, this.intention), 31, this.summary), 31), 31, this.nextContactTime), 31, this.wechatNumber), 31, this.groupId), 31, this.planCustomerGroupId));
    }

    public String toString()
    {
        String v2_1 = this.summary;
        int v3 = this.progress;
        String v4 = this.nextContactTime;
        String v5 = this.wechatNumber;
        String v6 = this.groupId;
        String v7 = this.planCustomerGroupId;
        String v11_2 = this.normalTagJson;
        StringBuilder v0_1 = ax3.t("AnalyzeResultAttach(tipType=", this.tipType, ", intention=", this.intention, ", summary=");
        qq0.v(v0_1, v2_1, ", progress=", v3, ", nextContactTime=");
        qq0.x(v0_1, v4, ", wechatNumber=", v5, ", groupId=");
        qq0.x(v0_1, v6, ", planCustomerGroupId=", v7, ", normalTagJson=");
        return ee.k(v0_1, v11_2, ")");
    }
}
