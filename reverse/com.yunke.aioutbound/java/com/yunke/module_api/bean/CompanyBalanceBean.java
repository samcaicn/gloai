package com.yunke.module_api.bean;
public final class CompanyBalanceBean implements java.io.Serializable {
    private final int companyMonthlyActiveCount;
    private final int companyMonthlyPendingAllowance;
    private final int companyMonthlyRemaining;
    private final int customizeMinutes;
    private final int deductStrategy;
    private final Long expireTime;
    private final Integer isSubscribed;
    private int minutes;
    private final int monthlyMinutes;
    private final int personalMonthlyActiveCount;
    private final int personalMonthlyPendingAllowance;
    private final int personalMonthlyRemaining;
    private final Long registerTime;
    private String totalMinuter;
    private final int userCustomizeMinutes;
    private final int userMinutes;

    public CompanyBalanceBean(int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, int p11, Integer p12, int p13, Long p14, Long p15)
    {
        this.minutes = p1;
        this.customizeMinutes = p2;
        this.userMinutes = p3;
        this.userCustomizeMinutes = p4;
        this.monthlyMinutes = p5;
        this.personalMonthlyRemaining = p6;
        this.companyMonthlyRemaining = p7;
        this.companyMonthlyActiveCount = p8;
        this.personalMonthlyActiveCount = p9;
        this.companyMonthlyPendingAllowance = p10;
        this.personalMonthlyPendingAllowance = p11;
        this.isSubscribed = p12;
        this.deductStrategy = p13;
        this.expireTime = p14;
        this.registerTime = p15;
        this.totalMinuter = "0";
        return;
    }

    public synthetic CompanyBalanceBean(int p20, int p21, int p22, int p23, int p24, int p25, int p26, int p27, int p28, int p29, int p30, Integer p31, int p32, Long p33, Long p34, int p35, kotlin.jvm.internal.DefaultConstructorMarker p36)
    {
        int v4;
        if ((p35 & 1) == 0) {
            v4 = p20;
        } else {
            v4 = 0;
        }
        int v5;
        if ((p35 & 2) == 0) {
            v5 = p21;
        } else {
            v5 = 0;
        }
        int v6;
        if ((p35 & 4) == 0) {
            v6 = p22;
        } else {
            v6 = 0;
        }
        int v7;
        if ((p35 & 8) == 0) {
            v7 = p23;
        } else {
            v7 = 0;
        }
        int v8;
        if ((p35 & 16) == 0) {
            v8 = p24;
        } else {
            v8 = 0;
        }
        int v9;
        if ((p35 & 32) == 0) {
            v9 = p25;
        } else {
            v9 = 0;
        }
        int v10;
        if ((p35 & 64) == 0) {
            v10 = p26;
        } else {
            v10 = 0;
        }
        int v11;
        if ((p35 & 128) == 0) {
            v11 = p27;
        } else {
            v11 = 0;
        }
        int v12;
        if ((p35 & 256) == 0) {
            v12 = p28;
        } else {
            v12 = 0;
        }
        int v13;
        if ((p35 & 512) == 0) {
            v13 = p29;
        } else {
            v13 = 0;
        }
        int v14;
        if ((p35 & 1024) == 0) {
            v14 = p30;
        } else {
            v14 = 0;
        }
        int v16;
        if ((p35 & 4096) == 0) {
            v16 = p32;
        } else {
            v16 = 0;
        }
        this(v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, p31, v16, p33, p34);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CompanyBalanceBean copy$default(com.yunke.module_api.bean.CompanyBalanceBean p16, int p17, int p18, int p19, int p20, int p21, int p22, int p23, int p24, int p25, int p26, int p27, Integer p28, int p29, Long p30, Long p31, int p32, Object p33)
    {
        int v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.minutes;
        }
        int v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.customizeMinutes;
        }
        int v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.userMinutes;
        }
        int v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.userCustomizeMinutes;
        }
        int v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.monthlyMinutes;
        }
        int v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.personalMonthlyRemaining;
        }
        int v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.companyMonthlyRemaining;
        }
        int v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.companyMonthlyActiveCount;
        }
        int v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.personalMonthlyActiveCount;
        }
        int v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.companyMonthlyPendingAllowance;
        }
        int v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.personalMonthlyPendingAllowance;
        }
        Integer v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.isSubscribed;
        }
        int v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.deductStrategy;
        }
        Long v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.expireTime;
        }
        Long v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.registerTime;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final int component1()
    {
        return this.minutes;
    }

    public final int component10()
    {
        return this.companyMonthlyPendingAllowance;
    }

    public final int component11()
    {
        return this.personalMonthlyPendingAllowance;
    }

    public final Integer component12()
    {
        return this.isSubscribed;
    }

    public final int component13()
    {
        return this.deductStrategy;
    }

    public final Long component14()
    {
        return this.expireTime;
    }

    public final Long component15()
    {
        return this.registerTime;
    }

    public final int component2()
    {
        return this.customizeMinutes;
    }

    public final int component3()
    {
        return this.userMinutes;
    }

    public final int component4()
    {
        return this.userCustomizeMinutes;
    }

    public final int component5()
    {
        return this.monthlyMinutes;
    }

    public final int component6()
    {
        return this.personalMonthlyRemaining;
    }

    public final int component7()
    {
        return this.companyMonthlyRemaining;
    }

    public final int component8()
    {
        return this.companyMonthlyActiveCount;
    }

    public final int component9()
    {
        return this.personalMonthlyActiveCount;
    }

    public final com.yunke.module_api.bean.CompanyBalanceBean copy(int p17, int p18, int p19, int p20, int p21, int p22, int p23, int p24, int p25, int p26, int p27, Integer p28, int p29, Long p30, Long p31)
    {
        return new com.yunke.module_api.bean.CompanyBalanceBean(p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CompanyBalanceBean)) {
                if (this.minutes == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).minutes) {
                    if (this.customizeMinutes == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).customizeMinutes) {
                        if (this.userMinutes == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).userMinutes) {
                            if (this.userCustomizeMinutes == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).userCustomizeMinutes) {
                                if (this.monthlyMinutes == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).monthlyMinutes) {
                                    if (this.personalMonthlyRemaining == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).personalMonthlyRemaining) {
                                        if (this.companyMonthlyRemaining == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).companyMonthlyRemaining) {
                                            if (this.companyMonthlyActiveCount == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).companyMonthlyActiveCount) {
                                                if (this.personalMonthlyActiveCount == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).personalMonthlyActiveCount) {
                                                    if (this.companyMonthlyPendingAllowance == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).companyMonthlyPendingAllowance) {
                                                        if (this.personalMonthlyPendingAllowance == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).personalMonthlyPendingAllowance) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.isSubscribed, ((com.yunke.module_api.bean.CompanyBalanceBean) p5).isSubscribed)) {
                                                                if (this.deductStrategy == ((com.yunke.module_api.bean.CompanyBalanceBean) p5).deductStrategy) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.expireTime, ((com.yunke.module_api.bean.CompanyBalanceBean) p5).expireTime)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.registerTime, ((com.yunke.module_api.bean.CompanyBalanceBean) p5).registerTime)) {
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

    public final int getCompanyMonthlyActiveCount()
    {
        return this.companyMonthlyActiveCount;
    }

    public final int getCompanyMonthlyPendingAllowance()
    {
        return this.companyMonthlyPendingAllowance;
    }

    public final int getCompanyMonthlyRemaining()
    {
        return this.companyMonthlyRemaining;
    }

    public final int getCustomizeMinutes()
    {
        return this.customizeMinutes;
    }

    public final int getDeductStrategy()
    {
        return this.deductStrategy;
    }

    public final Long getExpireTime()
    {
        return this.expireTime;
    }

    public final int getMinutes()
    {
        return this.minutes;
    }

    public final int getMonthlyMinutes()
    {
        return this.monthlyMinutes;
    }

    public final int getPersonalMonthlyActiveCount()
    {
        return this.personalMonthlyActiveCount;
    }

    public final int getPersonalMonthlyPendingAllowance()
    {
        return this.personalMonthlyPendingAllowance;
    }

    public final int getPersonalMonthlyRemaining()
    {
        return this.personalMonthlyRemaining;
    }

    public final Long getRegisterTime()
    {
        return this.registerTime;
    }

    public final String getTotalMinuter()
    {
        return this.totalMinuter;
    }

    public final int getUserCustomizeMinutes()
    {
        return this.userCustomizeMinutes;
    }

    public final int getUserMinutes()
    {
        return this.userMinutes;
    }

    public int hashCode()
    {
        int v2_9;
        int v0_10 = s12.c(this.personalMonthlyPendingAllowance, s12.c(this.companyMonthlyPendingAllowance, s12.c(this.personalMonthlyActiveCount, s12.c(this.companyMonthlyActiveCount, s12.c(this.companyMonthlyRemaining, s12.c(this.personalMonthlyRemaining, s12.c(this.monthlyMinutes, s12.c(this.userCustomizeMinutes, s12.c(this.userMinutes, s12.c(this.customizeMinutes, (Integer.hashCode(this.minutes) * 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int v2_8 = this.isSubscribed;
        int v3 = 0;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v2_12;
        int v0_14 = s12.c(this.deductStrategy, ((v0_10 + v2_9) * 31), 31);
        int v2_11 = this.expireTime;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v0_16 = ((v0_14 + v2_12) * 31);
        Long v4_1 = this.registerTime;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_16 + v3);
    }

    public final Integer isSubscribed()
    {
        return this.isSubscribed;
    }

    public final void setMinutes(int p1)
    {
        this.minutes = p1;
        return;
    }

    public final void setTotalMinuter(String p1)
    {
        p1.getClass();
        this.totalMinuter = p1;
        return;
    }

    public String toString()
    {
        int v3 = this.userMinutes;
        int v4 = this.userCustomizeMinutes;
        int v5 = this.monthlyMinutes;
        int v6 = this.personalMonthlyRemaining;
        int v7 = this.companyMonthlyRemaining;
        int v8 = this.companyMonthlyActiveCount;
        int v9 = this.personalMonthlyActiveCount;
        int v10 = this.companyMonthlyPendingAllowance;
        int v11 = this.personalMonthlyPendingAllowance;
        Integer v12 = this.isSubscribed;
        int v13 = this.deductStrategy;
        Long v17_1 = this.registerTime;
        Long v16 = this.expireTime;
        String v0_3 = ee.o("CompanyBalanceBean(minutes=", this.minutes, this.customizeMinutes, ", customizeMinutes=", ", userMinutes=");
        ax3.B(v0_3, v3, ", userCustomizeMinutes=", v4, ", monthlyMinutes=");
        ax3.B(v0_3, v5, ", personalMonthlyRemaining=", v6, ", companyMonthlyRemaining=");
        ax3.B(v0_3, v7, ", companyMonthlyActiveCount=", v8, ", personalMonthlyActiveCount=");
        ax3.B(v0_3, v9, ", companyMonthlyPendingAllowance=", v10, ", personalMonthlyPendingAllowance=");
        v0_3.append(v11);
        v0_3.append(", isSubscribed=");
        v0_3.append(v12);
        v0_3.append(", deductStrategy=");
        v0_3.append(v13);
        v0_3.append(", expireTime=");
        v0_3.append(v16);
        v0_3.append(", registerTime=");
        v0_3.append(v17_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}
