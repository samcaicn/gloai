package com.yunke.module_api.bean;
public final class RechargeRecordBean implements java.io.Serializable {
    private final Integer actualAmount;
    private final Long createTime;
    private final Integer effectiveType;
    private final String id;
    private final String largeModelNames;
    private final String orderNo;
    private final Integer payMethod;
    private final Integer payType;
    private final String rechargePoints;
    private final Integer rechargeType;
    private final String recordTime;
    private final Integer status;

    public RechargeRecordBean(String p1, String p2, String p3, Integer p4, Integer p5, Integer p6, Long p7, Integer p8, String p9, Integer p10, Integer p11, String p12)
    {
        this.id = p1;
        this.orderNo = p2;
        this.recordTime = p3;
        this.payMethod = p4;
        this.payType = p5;
        this.status = p6;
        this.createTime = p7;
        this.actualAmount = p8;
        this.rechargePoints = p9;
        this.rechargeType = p10;
        this.effectiveType = p11;
        this.largeModelNames = p12;
        return;
    }

    public synthetic RechargeRecordBean(String p15, String p16, String p17, Integer p18, Integer p19, Integer p20, Long p21, Integer p22, String p23, Integer p24, Integer p25, String p26, int p27, kotlin.jvm.internal.DefaultConstructorMarker p28)
    {
        String v13;
        if ((p27 & 2048) == 0) {
            v13 = p26;
        } else {
            v13 = 0;
        }
        this(p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, v13);
        return;
    }

    public static synthetic com.yunke.module_api.bean.RechargeRecordBean copy$default(com.yunke.module_api.bean.RechargeRecordBean p0, String p1, String p2, String p3, Integer p4, Integer p5, Integer p6, Long p7, Integer p8, String p9, Integer p10, Integer p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.orderNo;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.recordTime;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.payMethod;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.payType;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.status;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.createTime;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.actualAmount;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.rechargePoints;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.rechargeType;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.effectiveType;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.largeModelNames;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String component1()
    {
        return this.id;
    }

    public final Integer component10()
    {
        return this.rechargeType;
    }

    public final Integer component11()
    {
        return this.effectiveType;
    }

    public final String component12()
    {
        return this.largeModelNames;
    }

    public final String component2()
    {
        return this.orderNo;
    }

    public final String component3()
    {
        return this.recordTime;
    }

    public final Integer component4()
    {
        return this.payMethod;
    }

    public final Integer component5()
    {
        return this.payType;
    }

    public final Integer component6()
    {
        return this.status;
    }

    public final Long component7()
    {
        return this.createTime;
    }

    public final Integer component8()
    {
        return this.actualAmount;
    }

    public final String component9()
    {
        return this.rechargePoints;
    }

    public final com.yunke.module_api.bean.RechargeRecordBean copy(String p1, String p2, String p3, Integer p4, Integer p5, Integer p6, Long p7, Integer p8, String p9, Integer p10, Integer p11, String p12)
    {
        return new com.yunke.module_api.bean.RechargeRecordBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.RechargeRecordBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.RechargeRecordBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.orderNo, ((com.yunke.module_api.bean.RechargeRecordBean) p5).orderNo)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordTime, ((com.yunke.module_api.bean.RechargeRecordBean) p5).recordTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.payMethod, ((com.yunke.module_api.bean.RechargeRecordBean) p5).payMethod)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.payType, ((com.yunke.module_api.bean.RechargeRecordBean) p5).payType)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.module_api.bean.RechargeRecordBean) p5).status)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.module_api.bean.RechargeRecordBean) p5).createTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.actualAmount, ((com.yunke.module_api.bean.RechargeRecordBean) p5).actualAmount)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.rechargePoints, ((com.yunke.module_api.bean.RechargeRecordBean) p5).rechargePoints)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.rechargeType, ((com.yunke.module_api.bean.RechargeRecordBean) p5).rechargeType)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.effectiveType, ((com.yunke.module_api.bean.RechargeRecordBean) p5).effectiveType)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.largeModelNames, ((com.yunke.module_api.bean.RechargeRecordBean) p5).largeModelNames)) {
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

    public final Integer getActualAmount()
    {
        return this.actualAmount;
    }

    public final Long getCreateTime()
    {
        return this.createTime;
    }

    public final Integer getEffectiveType()
    {
        return this.effectiveType;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getLargeModelNames()
    {
        return this.largeModelNames;
    }

    public final String getOrderNo()
    {
        return this.orderNo;
    }

    public final Integer getPayMethod()
    {
        return this.payMethod;
    }

    public final Integer getPayType()
    {
        return this.payType;
    }

    public final String getRechargePoints()
    {
        return this.rechargePoints;
    }

    public final Integer getRechargeType()
    {
        return this.rechargeType;
    }

    public final String getRecordTime()
    {
        return this.recordTime;
    }

    public final Integer getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_17 = this.orderNo;
        if (v2_17 != 0) {
            v2_0 = v2_17.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.recordTime;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.payMethod;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.payType;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.status;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.createTime;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.actualAmount;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.rechargePoints;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        int v2_15 = this.rechargeType;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_19;
        int v0_20 = ((v0_18 + v2_16) * 31);
        int v2_18 = this.effectiveType;
        if (v2_18 != 0) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        int v0_22 = ((v0_20 + v2_19) * 31);
        String v3_1 = this.largeModelNames;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_22 + v1);
    }

    public String toString()
    {
        String v2_0 = this.recordTime;
        Integer v3 = this.payMethod;
        Integer v4 = this.payType;
        Integer v5 = this.status;
        Long v6 = this.createTime;
        Integer v7 = this.actualAmount;
        String v8 = this.rechargePoints;
        Integer v9 = this.rechargeType;
        Integer v10 = this.effectiveType;
        String v14_1 = this.largeModelNames;
        StringBuilder v0_1 = qq0.m("RechargeRecordBean(id=", this.id, ", orderNo=", this.orderNo, ", recordTime=");
        qq0.w(v0_1, v2_0, ", payMethod=", v3, ", payType=");
        s12.x(v0_1, v4, ", status=", v5, ", createTime=");
        v0_1.append(v6);
        v0_1.append(", actualAmount=");
        v0_1.append(v7);
        v0_1.append(", rechargePoints=");
        qq0.w(v0_1, v8, ", rechargeType=", v9, ", effectiveType=");
        v0_1.append(v10);
        v0_1.append(", largeModelNames=");
        v0_1.append(v14_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
