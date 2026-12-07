package com.yunke.module_api.bean;
public final class CallProxyBindItemBean implements java.io.Serializable {
    private final String bindPhone;
    private final int bindStatus;
    private final int channelType;
    private final int id;
    private final int isAxb;
    private final String seatAccount;
    private final String state;
    private final String telx;

    public CallProxyBindItemBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public CallProxyBindItemBean(int p1, String p2, String p3, String p4, int p5, String p6, int p7, int p8)
    {
        this.id = p1;
        this.bindPhone = p2;
        this.seatAccount = p3;
        this.state = p4;
        this.channelType = p5;
        this.telx = p6;
        this.bindStatus = p7;
        this.isAxb = p8;
        return;
    }

    public synthetic CallProxyBindItemBean(int p3, String p4, String p5, String p6, int p7, String p8, int p9, int p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p3 = 0;
        }
        if ((p11 & 2) != 0) {
            p4 = 0;
        }
        if ((p11 & 4) != 0) {
            p5 = 0;
        }
        if ((p11 & 8) != 0) {
            p6 = 0;
        }
        if ((p11 & 16) != 0) {
            p7 = 0;
        }
        if ((p11 & 32) != 0) {
            p8 = 0;
        }
        if ((p11 & 64) != 0) {
            p9 = 0;
        }
        if ((p11 & 128) != 0) {
            p10 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallProxyBindItemBean copy$default(com.yunke.module_api.bean.CallProxyBindItemBean p0, int p1, String p2, String p3, String p4, int p5, String p6, int p7, int p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.bindPhone;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.seatAccount;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.state;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.channelType;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.telx;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.bindStatus;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.isAxb;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.bindPhone;
    }

    public final String component3()
    {
        return this.seatAccount;
    }

    public final String component4()
    {
        return this.state;
    }

    public final int component5()
    {
        return this.channelType;
    }

    public final String component6()
    {
        return this.telx;
    }

    public final int component7()
    {
        return this.bindStatus;
    }

    public final int component8()
    {
        return this.isAxb;
    }

    public final com.yunke.module_api.bean.CallProxyBindItemBean copy(int p1, String p2, String p3, String p4, int p5, String p6, int p7, int p8)
    {
        return new com.yunke.module_api.bean.CallProxyBindItemBean(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CallProxyBindItemBean)) {
                if (this.id == ((com.yunke.module_api.bean.CallProxyBindItemBean) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.bindPhone, ((com.yunke.module_api.bean.CallProxyBindItemBean) p5).bindPhone)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.seatAccount, ((com.yunke.module_api.bean.CallProxyBindItemBean) p5).seatAccount)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.state, ((com.yunke.module_api.bean.CallProxyBindItemBean) p5).state)) {
                                if (this.channelType == ((com.yunke.module_api.bean.CallProxyBindItemBean) p5).channelType) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.telx, ((com.yunke.module_api.bean.CallProxyBindItemBean) p5).telx)) {
                                        if (this.bindStatus == ((com.yunke.module_api.bean.CallProxyBindItemBean) p5).bindStatus) {
                                            if (this.isAxb == ((com.yunke.module_api.bean.CallProxyBindItemBean) p5).isAxb) {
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
            return 1;
        }
    }

    public final String getBindPhone()
    {
        return this.bindPhone;
    }

    public final int getBindStatus()
    {
        return this.bindStatus;
    }

    public final int getChannelType()
    {
        return this.channelType;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getSeatAccount()
    {
        return this.seatAccount;
    }

    public final String getState()
    {
        return this.state;
    }

    public final String getTelx()
    {
        return this.telx;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_12 = (Integer.hashCode(this.id) * 31);
        int v2_8 = this.bindPhone;
        int v3 = 0;
        if (v2_8 != 0) {
            v2_0 = v2_8.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_12 + v2_0) * 31);
        int v2_1 = this.seatAccount;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.state;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_8 = s12.c(this.channelType, ((v0_4 + v2_4) * 31), 31);
        int v2_6 = this.telx;
        if (v2_6 != 0) {
            v3 = v2_6.hashCode();
        }
        return (Integer.hashCode(this.isAxb) + s12.c(this.bindStatus, ((v0_8 + v3) * 31), 31));
    }

    public final int isAxb()
    {
        return this.isAxb;
    }

    public String toString()
    {
        String v2_1 = this.seatAccount;
        String v3 = this.state;
        int v4 = this.channelType;
        String v5 = this.telx;
        int v6 = this.bindStatus;
        String v10_3 = this.isAxb;
        StringBuilder v0_1 = ax3.t("CallProxyBindItemBean(id=", this.id, ", bindPhone=", this.bindPhone, ", seatAccount=");
        qq0.x(v0_1, v2_1, ", state=", v3, ", channelType=");
        qq0.t(v0_1, v4, ", telx=", v5, ", bindStatus=");
        v0_1.append(v6);
        v0_1.append(", isAxb=");
        v0_1.append(v10_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
