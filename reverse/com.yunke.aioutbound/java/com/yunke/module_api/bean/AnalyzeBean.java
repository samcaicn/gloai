package com.yunke.module_api.bean;
public final class AnalyzeBean implements java.io.Serializable {
    private final String callActionId;
    private final java.util.Map extraInfo;
    private final String nextContactTime;
    private final String planCustomerGroupId;
    private final String salesProgressId;
    private final String summary;
    private final String tipSuperNameOne;
    private final String tipSuperNameTwo;
    private final Integer tipType;
    private final String wechatNumber;

    public AnalyzeBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, Integer p8, String p9, java.util.Map p10)
    {
        this.tipSuperNameOne = p1;
        this.tipSuperNameTwo = p2;
        this.planCustomerGroupId = p3;
        this.salesProgressId = p4;
        this.nextContactTime = p5;
        this.summary = p6;
        this.callActionId = p7;
        this.tipType = p8;
        this.wechatNumber = p9;
        this.extraInfo = p10;
        return;
    }

    public synthetic AnalyzeBean(String p13, String p14, String p15, String p16, String p17, String p18, String p19, Integer p20, String p21, java.util.Map p22, int p23, kotlin.jvm.internal.DefaultConstructorMarker p24)
    {
        java.util.Map v11;
        if ((p23 & 512) == 0) {
            v11 = p22;
        } else {
            v11 = 0;
        }
        this(p13, p14, p15, p16, p17, p18, p19, p20, p21, v11);
        return;
    }

    public static synthetic com.yunke.module_api.bean.AnalyzeBean copy$default(com.yunke.module_api.bean.AnalyzeBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, Integer p8, String p9, java.util.Map p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.tipSuperNameOne;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.tipSuperNameTwo;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.planCustomerGroupId;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.salesProgressId;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.nextContactTime;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.summary;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.callActionId;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.tipType;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.wechatNumber;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.extraInfo;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final String component1()
    {
        return this.tipSuperNameOne;
    }

    public final java.util.Map component10()
    {
        return this.extraInfo;
    }

    public final String component2()
    {
        return this.tipSuperNameTwo;
    }

    public final String component3()
    {
        return this.planCustomerGroupId;
    }

    public final String component4()
    {
        return this.salesProgressId;
    }

    public final String component5()
    {
        return this.nextContactTime;
    }

    public final String component6()
    {
        return this.summary;
    }

    public final String component7()
    {
        return this.callActionId;
    }

    public final Integer component8()
    {
        return this.tipType;
    }

    public final String component9()
    {
        return this.wechatNumber;
    }

    public final com.yunke.module_api.bean.AnalyzeBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, Integer p8, String p9, java.util.Map p10)
    {
        return new com.yunke.module_api.bean.AnalyzeBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.AnalyzeBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tipSuperNameOne, ((com.yunke.module_api.bean.AnalyzeBean) p5).tipSuperNameOne)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.tipSuperNameTwo, ((com.yunke.module_api.bean.AnalyzeBean) p5).tipSuperNameTwo)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.planCustomerGroupId, ((com.yunke.module_api.bean.AnalyzeBean) p5).planCustomerGroupId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.salesProgressId, ((com.yunke.module_api.bean.AnalyzeBean) p5).salesProgressId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.nextContactTime, ((com.yunke.module_api.bean.AnalyzeBean) p5).nextContactTime)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.summary, ((com.yunke.module_api.bean.AnalyzeBean) p5).summary)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callActionId, ((com.yunke.module_api.bean.AnalyzeBean) p5).callActionId)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.tipType, ((com.yunke.module_api.bean.AnalyzeBean) p5).tipType)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatNumber, ((com.yunke.module_api.bean.AnalyzeBean) p5).wechatNumber)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.extraInfo, ((com.yunke.module_api.bean.AnalyzeBean) p5).extraInfo)) {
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

    public final java.util.Map getExtraInfo()
    {
        return this.extraInfo;
    }

    public final String getNextContactTime()
    {
        return this.nextContactTime;
    }

    public final String getPlanCustomerGroupId()
    {
        return this.planCustomerGroupId;
    }

    public final String getSalesProgressId()
    {
        return this.salesProgressId;
    }

    public final String getSummary()
    {
        return this.summary;
    }

    public final String getTipSuperNameOne()
    {
        return this.tipSuperNameOne;
    }

    public final String getTipSuperNameTwo()
    {
        return this.tipSuperNameTwo;
    }

    public final Integer getTipType()
    {
        return this.tipType;
    }

    public final String getWechatNumber()
    {
        return this.wechatNumber;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.tipSuperNameOne;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_15 = this.tipSuperNameTwo;
        if (v2_15 != 0) {
            v2_0 = v2_15.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.planCustomerGroupId;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.salesProgressId;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.nextContactTime;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.summary;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.callActionId;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.tipType;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.wechatNumber;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v0_18 = ((v0_15 + v2_14) * 31);
        java.util.Map v3_1 = this.extraInfo;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_18 + v1);
    }

    public String toString()
    {
        String v2_1 = this.planCustomerGroupId;
        String v3 = this.salesProgressId;
        String v4 = this.nextContactTime;
        String v5 = this.summary;
        String v6 = this.callActionId;
        Integer v7 = this.tipType;
        String v8 = this.wechatNumber;
        String v12_3 = this.extraInfo;
        StringBuilder v0_1 = qq0.m("AnalyzeBean(tipSuperNameOne=", this.tipSuperNameOne, ", tipSuperNameTwo=", this.tipSuperNameTwo, ", planCustomerGroupId=");
        qq0.x(v0_1, v2_1, ", salesProgressId=", v3, ", nextContactTime=");
        qq0.x(v0_1, v4, ", summary=", v5, ", callActionId=");
        qq0.w(v0_1, v6, ", tipType=", v7, ", wechatNumber=");
        v0_1.append(v8);
        v0_1.append(", extraInfo=");
        v0_1.append(v12_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
