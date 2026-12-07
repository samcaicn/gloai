package com.yunke.module_api.bean;
public final class AdPlatformOptionBean implements java.io.Serializable {
    private final String accountName;
    private final String code;
    private final String id;
    private final String name;
    private final String platformCode;

    public AdPlatformOptionBean()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public AdPlatformOptionBean(String p1, String p2, String p3, String p4, String p5)
    {
        this.code = p1;
        this.name = p2;
        this.id = p3;
        this.accountName = p4;
        this.platformCode = p5;
        return;
    }

    public synthetic AdPlatformOptionBean(String p2, String p3, String p4, String p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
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

    public static synthetic com.yunke.module_api.bean.AdPlatformOptionBean copy$default(com.yunke.module_api.bean.AdPlatformOptionBean p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.id;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.accountName;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.platformCode;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.code;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.id;
    }

    public final String component4()
    {
        return this.accountName;
    }

    public final String component5()
    {
        return this.platformCode;
    }

    public final com.yunke.module_api.bean.AdPlatformOptionBean copy(String p1, String p2, String p3, String p4, String p5)
    {
        return new com.yunke.module_api.bean.AdPlatformOptionBean(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.AdPlatformOptionBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.module_api.bean.AdPlatformOptionBean) p5).code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.AdPlatformOptionBean) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.AdPlatformOptionBean) p5).id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.accountName, ((com.yunke.module_api.bean.AdPlatformOptionBean) p5).accountName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platformCode, ((com.yunke.module_api.bean.AdPlatformOptionBean) p5).platformCode)) {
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

    public final String getAccountName()
    {
        return this.accountName;
    }

    public final String getCode()
    {
        return this.code;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPlatformCode()
    {
        return this.platformCode;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.code;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        int v2_0;
        int v0_9 = (v0_8 * 31);
        int v2_5 = this.name;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.id;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.accountName;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v3_1 = this.platformCode;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_6 + v1);
    }

    public String toString()
    {
        String v2 = this.id;
        String v3 = this.accountName;
        String v7_2 = this.platformCode;
        StringBuilder v0_1 = qq0.m("AdPlatformOptionBean(code=", this.code, ", name=", this.name, ", id=");
        qq0.x(v0_1, v2, ", accountName=", v3, ", platformCode=");
        return ee.k(v0_1, v7_2, ")");
    }
}
