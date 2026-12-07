package com.yunke.module_api.bean;
public final class LexStatusBean implements java.io.Serializable {
    private final String mobile;
    private final String realName;
    private final String regionCode;
    private final String regionName;
    private final String status;
    private final String statusName;

    public LexStatusBean(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        s12.t(p1, p2, p3);
        this.mobile = p1;
        this.regionCode = p2;
        this.regionName = p3;
        this.status = p4;
        this.statusName = p5;
        this.realName = p6;
        return;
    }

    public static synthetic com.yunke.module_api.bean.LexStatusBean copy$default(com.yunke.module_api.bean.LexStatusBean p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.mobile;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.regionCode;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.regionName;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.status;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.statusName;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.realName;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.mobile;
    }

    public final String component2()
    {
        return this.regionCode;
    }

    public final String component3()
    {
        return this.regionName;
    }

    public final String component4()
    {
        return this.status;
    }

    public final String component5()
    {
        return this.statusName;
    }

    public final String component6()
    {
        return this.realName;
    }

    public final com.yunke.module_api.bean.LexStatusBean copy(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        return new com.yunke.module_api.bean.LexStatusBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.LexStatusBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.mobile, ((com.yunke.module_api.bean.LexStatusBean) p5).mobile)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.regionCode, ((com.yunke.module_api.bean.LexStatusBean) p5).regionCode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.regionName, ((com.yunke.module_api.bean.LexStatusBean) p5).regionName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.module_api.bean.LexStatusBean) p5).status)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.statusName, ((com.yunke.module_api.bean.LexStatusBean) p5).statusName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.realName, ((com.yunke.module_api.bean.LexStatusBean) p5).realName)) {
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
            return 1;
        }
    }

    public final String getMobile()
    {
        return this.mobile;
    }

    public final String getRealName()
    {
        return this.realName;
    }

    public final String getRegionCode()
    {
        return this.regionCode;
    }

    public final String getRegionName()
    {
        return this.regionName;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public final String getStatusName()
    {
        return this.statusName;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_1 = ax3.b(ax3.b((this.mobile.hashCode() * 31), 31, this.regionCode), 31, this.regionName);
        int v2_0 = this.status;
        int v3 = 0;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_3 = ((v0_1 + v2_1) * 31);
        int v2_2 = this.statusName;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v0_6 = ((v0_3 + v2_3) * 31);
        String v4_1 = this.realName;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_6 + v3);
    }

    public String toString()
    {
        String v2_1 = this.regionName;
        String v3 = this.status;
        String v4 = this.statusName;
        String v8_2 = this.realName;
        StringBuilder v0_1 = qq0.m("LexStatusBean(mobile=", this.mobile, ", regionCode=", this.regionCode, ", regionName=");
        qq0.x(v0_1, v2_1, ", status=", v3, ", statusName=");
        return s12.l(v0_1, v4, ", realName=", v8_2, ")");
    }
}
