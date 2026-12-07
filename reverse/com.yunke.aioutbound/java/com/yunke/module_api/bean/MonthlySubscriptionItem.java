package com.yunke.module_api.bean;
public final class MonthlySubscriptionItem implements java.io.Serializable {
    private final int allowanceMinutes;
    private final Long createTime;
    private final Long effectiveEnd;
    private final Long effectiveStart;
    private final int effectiveStatus;
    private final int effectiveType;
    private final String id;
    private final String largeModelNames;
    private final String largeModels;
    private final int packageCategory;
    private final String packageId;
    private final String packageName;
    private final int remainingMinutes;
    private final int subscriberType;
    private final int usedMinutes;

    public MonthlySubscriptionItem()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        return;
    }

    public MonthlySubscriptionItem(String p1, String p2, String p3, int p4, int p5, int p6, Long p7, Long p8, Long p9, int p10, int p11, int p12, int p13, String p14, String p15)
    {
        this.id = p1;
        this.packageId = p2;
        this.packageName = p3;
        this.packageCategory = p4;
        this.subscriberType = p5;
        this.effectiveType = p6;
        this.effectiveStart = p7;
        this.effectiveEnd = p8;
        this.createTime = p9;
        this.effectiveStatus = p10;
        this.allowanceMinutes = p11;
        this.usedMinutes = p12;
        this.remainingMinutes = p13;
        this.largeModels = p14;
        this.largeModelNames = p15;
        return;
    }

    public synthetic MonthlySubscriptionItem(String p17, String p18, String p19, int p20, int p21, int p22, Long p23, Long p24, Long p25, int p26, int p27, int p28, int p29, String p30, String p31, int p32, kotlin.jvm.internal.DefaultConstructorMarker p33)
    {
        String v1_1;
        if ((p32 & 1) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = 0;
        }
        String v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = 0;
        }
        int v5_1;
        int v6 = 0;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = 0;
        }
        int v7_1;
        if ((p32 & 16) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = 0;
        }
        int v8_1;
        if ((p32 & 32) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = 0;
        }
        Long v9_1;
        if ((p32 & 64) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = 0;
        }
        Long v10_1;
        if ((p32 & 128) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = 0;
        }
        Long v11_1;
        if ((p32 & 256) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = 0;
        }
        int v12_1;
        if ((p32 & 512) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = 0;
        }
        int v13_1;
        if ((p32 & 1024) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = 0;
        }
        int v14_1;
        if ((p32 & 2048) == 0) {
            v14_1 = p28;
        } else {
            v14_1 = 0;
        }
        if ((p32 & 4096) == 0) {
            v6 = p29;
        }
        String v15_2;
        if ((p32 & 8192) == 0) {
            v15_2 = p30;
        } else {
            v15_2 = 0;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = 0;
        }
        this(v1_1, v3_1, v4_1, v5_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v6, v15_2, v32_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.MonthlySubscriptionItem copy$default(com.yunke.module_api.bean.MonthlySubscriptionItem p16, String p17, String p18, String p19, int p20, int p21, int p22, Long p23, Long p24, Long p25, int p26, int p27, int p28, int p29, String p30, String p31, int p32, Object p33)
    {
        String v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.id;
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.packageId;
        }
        String v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.packageName;
        }
        int v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.packageCategory;
        }
        int v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.subscriberType;
        }
        int v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.effectiveType;
        }
        Long v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.effectiveStart;
        }
        Long v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.effectiveEnd;
        }
        Long v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.createTime;
        }
        int v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.effectiveStatus;
        }
        int v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.allowanceMinutes;
        }
        int v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.usedMinutes;
        }
        int v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.remainingMinutes;
        }
        String v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.largeModels;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.largeModelNames;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component10()
    {
        return this.effectiveStatus;
    }

    public final int component11()
    {
        return this.allowanceMinutes;
    }

    public final int component12()
    {
        return this.usedMinutes;
    }

    public final int component13()
    {
        return this.remainingMinutes;
    }

    public final String component14()
    {
        return this.largeModels;
    }

    public final String component15()
    {
        return this.largeModelNames;
    }

    public final String component2()
    {
        return this.packageId;
    }

    public final String component3()
    {
        return this.packageName;
    }

    public final int component4()
    {
        return this.packageCategory;
    }

    public final int component5()
    {
        return this.subscriberType;
    }

    public final int component6()
    {
        return this.effectiveType;
    }

    public final Long component7()
    {
        return this.effectiveStart;
    }

    public final Long component8()
    {
        return this.effectiveEnd;
    }

    public final Long component9()
    {
        return this.createTime;
    }

    public final com.yunke.module_api.bean.MonthlySubscriptionItem copy(String p17, String p18, String p19, int p20, int p21, int p22, Long p23, Long p24, Long p25, int p26, int p27, int p28, int p29, String p30, String p31)
    {
        return new com.yunke.module_api.bean.MonthlySubscriptionItem(p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.MonthlySubscriptionItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.packageId, ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).packageId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.packageName, ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).packageName)) {
                            if (this.packageCategory == ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).packageCategory) {
                                if (this.subscriberType == ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).subscriberType) {
                                    if (this.effectiveType == ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).effectiveType) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.effectiveStart, ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).effectiveStart)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.effectiveEnd, ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).effectiveEnd)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).createTime)) {
                                                    if (this.effectiveStatus == ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).effectiveStatus) {
                                                        if (this.allowanceMinutes == ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).allowanceMinutes) {
                                                            if (this.usedMinutes == ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).usedMinutes) {
                                                                if (this.remainingMinutes == ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).remainingMinutes) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.largeModels, ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).largeModels)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.largeModelNames, ((com.yunke.module_api.bean.MonthlySubscriptionItem) p5).largeModelNames)) {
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

    public final int getAllowanceMinutes()
    {
        return this.allowanceMinutes;
    }

    public final Long getCreateTime()
    {
        return this.createTime;
    }

    public final Long getEffectiveEnd()
    {
        return this.effectiveEnd;
    }

    public final Long getEffectiveStart()
    {
        return this.effectiveStart;
    }

    public final int getEffectiveStatus()
    {
        return this.effectiveStatus;
    }

    public final int getEffectiveType()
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

    public final String getLargeModels()
    {
        return this.largeModels;
    }

    public final int getPackageCategory()
    {
        return this.packageCategory;
    }

    public final String getPackageId()
    {
        return this.packageId;
    }

    public final String getPackageName()
    {
        return this.packageName;
    }

    public final int getRemainingMinutes()
    {
        return this.remainingMinutes;
    }

    public final int getSubscriberType()
    {
        return this.subscriberType;
    }

    public final int getUsedMinutes()
    {
        return this.usedMinutes;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v3_0;
        int v0_20 = (v0_10 * 31);
        int v3_18 = this.packageId;
        if (v3_18 != 0) {
            v3_0 = v3_18.hashCode();
        } else {
            v3_0 = 0;
        }
        int v3_2;
        int v0_2 = ((v0_20 + v3_0) * 31);
        int v3_1 = this.packageName;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        int v3_7;
        int v0_7 = s12.c(this.effectiveType, s12.c(this.subscriberType, s12.c(this.packageCategory, ((v0_2 + v3_2) * 31), 31), 31), 31);
        int v3_6 = this.effectiveStart;
        if (v3_6 != 0) {
            v3_7 = v3_6.hashCode();
        } else {
            v3_7 = 0;
        }
        int v3_9;
        int v0_9 = ((v0_7 + v3_7) * 31);
        int v3_8 = this.effectiveEnd;
        if (v3_8 != 0) {
            v3_9 = v3_8.hashCode();
        } else {
            v3_9 = 0;
        }
        int v3_11;
        int v0_12 = ((v0_9 + v3_9) * 31);
        int v3_10 = this.createTime;
        if (v3_10 != 0) {
            v3_11 = v3_10.hashCode();
        } else {
            v3_11 = 0;
        }
        int v3_17;
        int v0_18 = s12.c(this.remainingMinutes, s12.c(this.usedMinutes, s12.c(this.allowanceMinutes, s12.c(this.effectiveStatus, ((v0_12 + v3_11) * 31), 31), 31), 31), 31);
        int v3_16 = this.largeModels;
        if (v3_16 != 0) {
            v3_17 = v3_16.hashCode();
        } else {
            v3_17 = 0;
        }
        int v0_21 = ((v0_18 + v3_17) * 31);
        String v4_1 = this.largeModelNames;
        if (v4_1 != null) {
            v1 = v4_1.hashCode();
        }
        return (v0_21 + v1);
    }

    public String toString()
    {
        int v3_0 = this.packageName;
        int v4 = this.packageCategory;
        int v5 = this.subscriberType;
        int v6 = this.effectiveType;
        Long v7 = this.effectiveStart;
        Long v8 = this.effectiveEnd;
        Long v9 = this.createTime;
        int v10 = this.effectiveStatus;
        int v11 = this.allowanceMinutes;
        int v12 = this.usedMinutes;
        String v14 = this.largeModels;
        String v17_1 = this.largeModelNames;
        int v16 = this.remainingMinutes;
        String v0_3 = qq0.m("MonthlySubscriptionItem(id=", this.id, ", packageId=", this.packageId, ", packageName=");
        qq0.v(v0_3, v3_0, ", packageCategory=", v4, ", subscriberType=");
        ax3.B(v0_3, v5, ", effectiveType=", v6, ", effectiveStart=");
        v0_3.append(v7);
        v0_3.append(", effectiveEnd=");
        v0_3.append(v8);
        v0_3.append(", createTime=");
        v0_3.append(v9);
        v0_3.append(", effectiveStatus=");
        v0_3.append(v10);
        v0_3.append(", allowanceMinutes=");
        ax3.B(v0_3, v11, ", usedMinutes=", v12, ", remainingMinutes=");
        qq0.t(v0_3, v16, ", largeModels=", v14, ", largeModelNames=");
        return ee.k(v0_3, v17_1, ")");
    }
}
