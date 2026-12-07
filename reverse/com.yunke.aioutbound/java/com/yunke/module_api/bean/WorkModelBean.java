package com.yunke.module_api.bean;
public final class WorkModelBean implements java.io.Serializable {
    private final String code;
    private final String icon;
    private final Long id;
    private boolean isSelect;
    private final String name;
    private final String provider;

    public WorkModelBean(Long p1, String p2, String p3, String p4, String p5)
    {
        this.id = p1;
        this.code = p2;
        this.name = p3;
        this.provider = p4;
        this.icon = p5;
        return;
    }

    public static synthetic com.yunke.module_api.bean.WorkModelBean copy$default(com.yunke.module_api.bean.WorkModelBean p0, Long p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.code;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.provider;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.icon;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final Long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.code;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.provider;
    }

    public final String component5()
    {
        return this.icon;
    }

    public final com.yunke.module_api.bean.WorkModelBean copy(Long p1, String p2, String p3, String p4, String p5)
    {
        return new com.yunke.module_api.bean.WorkModelBean(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.WorkModelBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.WorkModelBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.module_api.bean.WorkModelBean) p5).code)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.WorkModelBean) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.provider, ((com.yunke.module_api.bean.WorkModelBean) p5).provider)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.icon, ((com.yunke.module_api.bean.WorkModelBean) p5).icon)) {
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

    public final String getCode()
    {
        return this.code;
    }

    public final String getIcon()
    {
        return this.icon;
    }

    public final Long getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getProvider()
    {
        return this.provider;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        int v2_0;
        int v0_9 = (v0_8 * 31);
        int v2_5 = this.code;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.name;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.provider;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v3_1 = this.icon;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_6 + v1);
    }

    public final boolean isSelect()
    {
        return this.isSelect;
    }

    public final void setSelect(boolean p1)
    {
        this.isSelect = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1_0 = this.code;
        String v2 = this.name;
        String v3 = this.provider;
        String v6_2 = this.icon;
        StringBuilder v4_1 = new StringBuilder("WorkModelBean(id=");
        v4_1.append(v0_0);
        v4_1.append(", code=");
        v4_1.append(v1_0);
        v4_1.append(", name=");
        qq0.x(v4_1, v2, ", provider=", v3, ", icon=");
        return ee.k(v4_1, v6_2, ")");
    }
}
