package com.yunke.module_api.bean;
public final class AdvancedFilterOption implements java.io.Serializable {
    private final String default;
    private final String key;
    private final Boolean multi;
    private final String name;
    private final java.util.List options;
    private final Boolean required;
    private final String type;

    public AdvancedFilterOption(String p1, String p2, String p3, Boolean p4, java.util.List p5, Boolean p6, String p7)
    {
        this.key = p1;
        this.name = p2;
        this.type = p3;
        this.multi = p4;
        this.options = p5;
        this.required = p6;
        this.default = p7;
        return;
    }

    public static synthetic com.yunke.module_api.bean.AdvancedFilterOption copy$default(com.yunke.module_api.bean.AdvancedFilterOption p0, String p1, String p2, String p3, Boolean p4, java.util.List p5, Boolean p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.key;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.type;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.multi;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.options;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.required;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.default;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.key;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.type;
    }

    public final Boolean component4()
    {
        return this.multi;
    }

    public final java.util.List component5()
    {
        return this.options;
    }

    public final Boolean component6()
    {
        return this.required;
    }

    public final String component7()
    {
        return this.default;
    }

    public final com.yunke.module_api.bean.AdvancedFilterOption copy(String p1, String p2, String p3, Boolean p4, java.util.List p5, Boolean p6, String p7)
    {
        return new com.yunke.module_api.bean.AdvancedFilterOption(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.AdvancedFilterOption)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.module_api.bean.AdvancedFilterOption) p5).key)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.AdvancedFilterOption) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.module_api.bean.AdvancedFilterOption) p5).type)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.multi, ((com.yunke.module_api.bean.AdvancedFilterOption) p5).multi)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.options, ((com.yunke.module_api.bean.AdvancedFilterOption) p5).options)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.required, ((com.yunke.module_api.bean.AdvancedFilterOption) p5).required)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.default, ((com.yunke.module_api.bean.AdvancedFilterOption) p5).default)) {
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

    public final String getDefault()
    {
        return this.default;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final Boolean getMulti()
    {
        return this.multi;
    }

    public final String getName()
    {
        return this.name;
    }

    public final java.util.List getOptions()
    {
        return this.options;
    }

    public final Boolean getRequired()
    {
        return this.required;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.key;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_13 = (v0_9 * 31);
        int v2_9 = this.name;
        if (v2_9 != 0) {
            v2_0 = v2_9.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_13 + v2_0) * 31);
        int v2_1 = this.type;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.multi;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.options;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.required;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_11 = ((v0_8 + v2_8) * 31);
        String v3_1 = this.default;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_11 + v1);
    }

    public String toString()
    {
        String v2 = this.type;
        Boolean v3 = this.multi;
        java.util.List v4 = this.options;
        Boolean v5 = this.required;
        String v9_2 = this.default;
        StringBuilder v0_1 = qq0.m("AdvancedFilterOption(key=", this.key, ", name=", this.name, ", type=");
        v0_1.append(v2);
        v0_1.append(", multi=");
        v0_1.append(v3);
        v0_1.append(", options=");
        v0_1.append(v4);
        v0_1.append(", required=");
        v0_1.append(v5);
        v0_1.append(", default=");
        return ee.k(v0_1, v9_2, ")");
    }
}
