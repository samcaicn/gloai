package com.yunke.module_api.bean;
public final class Level2Scene implements java.io.Serializable {
    private final java.util.List advancedFilterOption;
    private final Integer default;
    private final String desc;
    private final String level2ScenesId;
    private final String level2ScenesName;
    private final Integer max;
    private final Integer min;

    public Level2Scene(String p1, String p2, Integer p3, Integer p4, Integer p5, String p6, java.util.List p7)
    {
        this.level2ScenesId = p1;
        this.level2ScenesName = p2;
        this.max = p3;
        this.min = p4;
        this.default = p5;
        this.desc = p6;
        this.advancedFilterOption = p7;
        return;
    }

    public static synthetic com.yunke.module_api.bean.Level2Scene copy$default(com.yunke.module_api.bean.Level2Scene p0, String p1, String p2, Integer p3, Integer p4, Integer p5, String p6, java.util.List p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.level2ScenesId;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.level2ScenesName;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.max;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.min;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.default;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.desc;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.advancedFilterOption;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.level2ScenesId;
    }

    public final String component2()
    {
        return this.level2ScenesName;
    }

    public final Integer component3()
    {
        return this.max;
    }

    public final Integer component4()
    {
        return this.min;
    }

    public final Integer component5()
    {
        return this.default;
    }

    public final String component6()
    {
        return this.desc;
    }

    public final java.util.List component7()
    {
        return this.advancedFilterOption;
    }

    public final com.yunke.module_api.bean.Level2Scene copy(String p1, String p2, Integer p3, Integer p4, Integer p5, String p6, java.util.List p7)
    {
        return new com.yunke.module_api.bean.Level2Scene(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.Level2Scene)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.level2ScenesId, ((com.yunke.module_api.bean.Level2Scene) p5).level2ScenesId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.level2ScenesName, ((com.yunke.module_api.bean.Level2Scene) p5).level2ScenesName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.max, ((com.yunke.module_api.bean.Level2Scene) p5).max)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.min, ((com.yunke.module_api.bean.Level2Scene) p5).min)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.default, ((com.yunke.module_api.bean.Level2Scene) p5).default)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.desc, ((com.yunke.module_api.bean.Level2Scene) p5).desc)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.advancedFilterOption, ((com.yunke.module_api.bean.Level2Scene) p5).advancedFilterOption)) {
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

    public final java.util.List getAdvancedFilterOption()
    {
        return this.advancedFilterOption;
    }

    public final Integer getDefault()
    {
        return this.default;
    }

    public final String getDesc()
    {
        return this.desc;
    }

    public final String getLevel2ScenesId()
    {
        return this.level2ScenesId;
    }

    public final String getLevel2ScenesName()
    {
        return this.level2ScenesName;
    }

    public final Integer getMax()
    {
        return this.max;
    }

    public final Integer getMin()
    {
        return this.min;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.level2ScenesId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_13 = (v0_9 * 31);
        int v2_9 = this.level2ScenesName;
        if (v2_9 != 0) {
            v2_0 = v2_9.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_13 + v2_0) * 31);
        int v2_1 = this.max;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.min;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.default;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.desc;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_11 = ((v0_8 + v2_8) * 31);
        java.util.List v3_1 = this.advancedFilterOption;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_11 + v1);
    }

    public String toString()
    {
        String v2_1 = this.max;
        Integer v3 = this.min;
        Integer v4 = this.default;
        String v5 = this.desc;
        String v9_2 = this.advancedFilterOption;
        StringBuilder v0_1 = qq0.m("Level2Scene(level2ScenesId=", this.level2ScenesId, ", level2ScenesName=", this.level2ScenesName, ", max=");
        s12.x(v0_1, v2_1, ", min=", v3, ", default=");
        qq0.u(v0_1, v4, ", desc=", v5, ", advancedFilterOption=");
        return ax3.r(v0_1, v9_2, ")");
    }
}
