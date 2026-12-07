package com.yunke.module_api.bean;
public final class SubscriptionBean implements java.io.Serializable {
    private final Integer bonusMinutes;
    private final String durationLabel;
    private final Integer durationMonths;
    private final String id;
    private boolean isSelect;
    private final String planName;
    private final int planType;
    private float price;
    private final Integer priceFen;

    public SubscriptionBean(String p1, int p2, String p3, String p4, Integer p5, Integer p6, Integer p7)
    {
        p1.getClass();
        this.id = p1;
        this.planType = p2;
        this.planName = p3;
        this.durationLabel = p4;
        this.durationMonths = p5;
        this.bonusMinutes = p6;
        this.priceFen = p7;
        return;
    }

    public static synthetic com.yunke.module_api.bean.SubscriptionBean copy$default(com.yunke.module_api.bean.SubscriptionBean p0, String p1, int p2, String p3, String p4, Integer p5, Integer p6, Integer p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.planType;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.planName;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.durationLabel;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.durationMonths;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.bonusMinutes;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.priceFen;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.planType;
    }

    public final String component3()
    {
        return this.planName;
    }

    public final String component4()
    {
        return this.durationLabel;
    }

    public final Integer component5()
    {
        return this.durationMonths;
    }

    public final Integer component6()
    {
        return this.bonusMinutes;
    }

    public final Integer component7()
    {
        return this.priceFen;
    }

    public final com.yunke.module_api.bean.SubscriptionBean copy(String p1, int p2, String p3, String p4, Integer p5, Integer p6, Integer p7)
    {
        p1.getClass();
        return new com.yunke.module_api.bean.SubscriptionBean(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SubscriptionBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.SubscriptionBean) p5).id)) {
                    if (this.planType == ((com.yunke.module_api.bean.SubscriptionBean) p5).planType) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.planName, ((com.yunke.module_api.bean.SubscriptionBean) p5).planName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.durationLabel, ((com.yunke.module_api.bean.SubscriptionBean) p5).durationLabel)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.durationMonths, ((com.yunke.module_api.bean.SubscriptionBean) p5).durationMonths)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.bonusMinutes, ((com.yunke.module_api.bean.SubscriptionBean) p5).bonusMinutes)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.priceFen, ((com.yunke.module_api.bean.SubscriptionBean) p5).priceFen)) {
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
            return 1;
        }
    }

    public final Integer getBonusMinutes()
    {
        return this.bonusMinutes;
    }

    public final String getDurationLabel()
    {
        return this.durationLabel;
    }

    public final Integer getDurationMonths()
    {
        return this.durationMonths;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getPlanName()
    {
        return this.planName;
    }

    public final int getPlanType()
    {
        return this.planType;
    }

    public final float getPrice()
    {
        return this.price;
    }

    public final Integer getPriceFen()
    {
        return this.priceFen;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_12 = s12.c(this.planType, (this.id.hashCode() * 31), 31);
        int v2_8 = this.planName;
        int v3 = 0;
        if (v2_8 != 0) {
            v2_0 = v2_8.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_12 + v2_0) * 31);
        int v2_1 = this.durationLabel;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_5 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.durationMonths;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_7 = ((v0_5 + v2_4) * 31);
        int v2_5 = this.bonusMinutes;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_9 = ((v0_7 + v2_6) * 31);
        Integer v4_1 = this.priceFen;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_9 + v3);
    }

    public final boolean isSelect()
    {
        return this.isSelect;
    }

    public final void setPrice(float p1)
    {
        this.price = p1;
        return;
    }

    public final void setSelect(boolean p1)
    {
        this.isSelect = p1;
        return;
    }

    public String toString()
    {
        String v2_1 = this.planName;
        String v3 = this.durationLabel;
        Integer v4 = this.durationMonths;
        Integer v5 = this.bonusMinutes;
        String v9_3 = this.priceFen;
        StringBuilder v0_1 = ec4.h("SubscriptionBean(id=", this.planType, this.id, ", planType=", ", planName=");
        qq0.x(v0_1, v2_1, ", durationLabel=", v3, ", durationMonths=");
        s12.x(v0_1, v4, ", bonusMinutes=", v5, ", priceFen=");
        v0_1.append(v9_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
