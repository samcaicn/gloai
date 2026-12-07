package com.yunke.module_api.bean;
public final class RechargePaySuccessBean implements java.io.Serializable {
    private final Integer actualAmount;
    private final String orderNo;
    private final String pushTitle;
    private final Integer rechargePoints;
    private final String recordId;

    public RechargePaySuccessBean()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public RechargePaySuccessBean(String p1, String p2, Integer p3, Integer p4, String p5)
    {
        this.recordId = p1;
        this.orderNo = p2;
        this.rechargePoints = p3;
        this.actualAmount = p4;
        this.pushTitle = p5;
        return;
    }

    public synthetic RechargePaySuccessBean(String p2, String p3, Integer p4, Integer p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.module_api.bean.RechargePaySuccessBean copy$default(com.yunke.module_api.bean.RechargePaySuccessBean p0, String p1, String p2, Integer p3, Integer p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.recordId;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.orderNo;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.rechargePoints;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.actualAmount;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.pushTitle;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.recordId;
    }

    public final String component2()
    {
        return this.orderNo;
    }

    public final Integer component3()
    {
        return this.rechargePoints;
    }

    public final Integer component4()
    {
        return this.actualAmount;
    }

    public final String component5()
    {
        return this.pushTitle;
    }

    public final com.yunke.module_api.bean.RechargePaySuccessBean copy(String p1, String p2, Integer p3, Integer p4, String p5)
    {
        return new com.yunke.module_api.bean.RechargePaySuccessBean(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.RechargePaySuccessBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordId, ((com.yunke.module_api.bean.RechargePaySuccessBean) p5).recordId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.orderNo, ((com.yunke.module_api.bean.RechargePaySuccessBean) p5).orderNo)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.rechargePoints, ((com.yunke.module_api.bean.RechargePaySuccessBean) p5).rechargePoints)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.actualAmount, ((com.yunke.module_api.bean.RechargePaySuccessBean) p5).actualAmount)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.pushTitle, ((com.yunke.module_api.bean.RechargePaySuccessBean) p5).pushTitle)) {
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

    public final Integer getActualAmount()
    {
        return this.actualAmount;
    }

    public final String getOrderNo()
    {
        return this.orderNo;
    }

    public final String getPushTitle()
    {
        return this.pushTitle;
    }

    public final Integer getRechargePoints()
    {
        return this.rechargePoints;
    }

    public final String getRecordId()
    {
        return this.recordId;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.recordId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        int v2_0;
        int v0_9 = (v0_8 * 31);
        int v2_5 = this.orderNo;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.rechargePoints;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.actualAmount;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v3_1 = this.pushTitle;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_6 + v1);
    }

    public String toString()
    {
        Integer v2 = this.rechargePoints;
        Integer v3 = this.actualAmount;
        String v7_2 = this.pushTitle;
        StringBuilder v0_1 = qq0.m("RechargePaySuccessBean(recordId=", this.recordId, ", orderNo=", this.orderNo, ", rechargePoints=");
        s12.x(v0_1, v2, ", actualAmount=", v3, ", pushTitle=");
        return ee.k(v0_1, v7_2, ")");
    }
}
