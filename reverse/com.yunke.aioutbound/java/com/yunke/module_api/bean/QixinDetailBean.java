package com.yunke.module_api.bean;
public final class QixinDetailBean implements java.io.Serializable {
    private final String address;
    private final String econ_kind;
    private final String name;
    private final String oper_name;
    private final String regist_capi;
    private final String scope;

    public QixinDetailBean()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public QixinDetailBean(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        this.name = p1;
        this.address = p2;
        this.econ_kind = p3;
        this.oper_name = p4;
        this.regist_capi = p5;
        this.scope = p6;
        return;
    }

    public synthetic QixinDetailBean(String p2, String p3, String p4, String p5, String p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.module_api.bean.QixinDetailBean copy$default(com.yunke.module_api.bean.QixinDetailBean p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.address;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.econ_kind;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.oper_name;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.regist_capi;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.scope;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.address;
    }

    public final String component3()
    {
        return this.econ_kind;
    }

    public final String component4()
    {
        return this.oper_name;
    }

    public final String component5()
    {
        return this.regist_capi;
    }

    public final String component6()
    {
        return this.scope;
    }

    public final com.yunke.module_api.bean.QixinDetailBean copy(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        return new com.yunke.module_api.bean.QixinDetailBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.QixinDetailBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.QixinDetailBean) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.address, ((com.yunke.module_api.bean.QixinDetailBean) p5).address)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.econ_kind, ((com.yunke.module_api.bean.QixinDetailBean) p5).econ_kind)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.oper_name, ((com.yunke.module_api.bean.QixinDetailBean) p5).oper_name)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.regist_capi, ((com.yunke.module_api.bean.QixinDetailBean) p5).regist_capi)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.scope, ((com.yunke.module_api.bean.QixinDetailBean) p5).scope)) {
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

    public final String getAddress()
    {
        return this.address;
    }

    public final String getEcon_kind()
    {
        return this.econ_kind;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getOper_name()
    {
        return this.oper_name;
    }

    public final String getRegist_capi()
    {
        return this.regist_capi;
    }

    public final String getScope()
    {
        return this.scope;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.name;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v2_0;
        int v0_11 = (v0_10 * 31);
        int v2_7 = this.address;
        if (v2_7 != 0) {
            v2_0 = v2_7.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.econ_kind;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.oper_name;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.regist_capi;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_8 = ((v0_6 + v2_6) * 31);
        String v3_1 = this.scope;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_8 + v1);
    }

    public String toString()
    {
        String v2_1 = this.econ_kind;
        String v3 = this.oper_name;
        String v4 = this.regist_capi;
        String v8_2 = this.scope;
        StringBuilder v0_1 = qq0.m("QixinDetailBean(name=", this.name, ", address=", this.address, ", econ_kind=");
        qq0.x(v0_1, v2_1, ", oper_name=", v3, ", regist_capi=");
        return s12.l(v0_1, v4, ", scope=", v8_2, ")");
    }
}
