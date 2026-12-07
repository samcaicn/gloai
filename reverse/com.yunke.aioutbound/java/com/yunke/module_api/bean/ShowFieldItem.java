package com.yunke.module_api.bean;
public final class ShowFieldItem implements java.io.Serializable {
    private final String fn;
    private final int ft;
    private final int id;
    private final java.util.List options;
    private final com.yunke.module_api.bean.ShowFieldMeta showField;
    private final String t;
    private final java.util.List v;

    public ShowFieldItem()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public ShowFieldItem(int p1, String p2, int p3, com.yunke.module_api.bean.ShowFieldMeta p4, java.util.List p5, java.util.List p6, String p7)
    {
        this.id = p1;
        this.fn = p2;
        this.ft = p3;
        this.showField = p4;
        this.options = p5;
        this.v = p6;
        this.t = p7;
        return;
    }

    public synthetic ShowFieldItem(int p3, String p4, int p5, com.yunke.module_api.bean.ShowFieldMeta p6, java.util.List p7, java.util.List p8, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p3 = 0;
        }
        if ((p10 & 2) != 0) {
            p4 = 0;
        }
        if ((p10 & 4) != 0) {
            p5 = 0;
        }
        if ((p10 & 8) != 0) {
            p6 = 0;
        }
        if ((p10 & 16) != 0) {
            p7 = 0;
        }
        if ((p10 & 32) != 0) {
            p8 = 0;
        }
        if ((p10 & 64) != 0) {
            p9 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.module_api.bean.ShowFieldItem copy$default(com.yunke.module_api.bean.ShowFieldItem p0, int p1, String p2, int p3, com.yunke.module_api.bean.ShowFieldMeta p4, java.util.List p5, java.util.List p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.fn;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.ft;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.showField;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.options;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.v;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.t;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.fn;
    }

    public final int component3()
    {
        return this.ft;
    }

    public final com.yunke.module_api.bean.ShowFieldMeta component4()
    {
        return this.showField;
    }

    public final java.util.List component5()
    {
        return this.options;
    }

    public final java.util.List component6()
    {
        return this.v;
    }

    public final String component7()
    {
        return this.t;
    }

    public final com.yunke.module_api.bean.ShowFieldItem copy(int p1, String p2, int p3, com.yunke.module_api.bean.ShowFieldMeta p4, java.util.List p5, java.util.List p6, String p7)
    {
        return new com.yunke.module_api.bean.ShowFieldItem(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.ShowFieldItem)) {
                if (this.id == ((com.yunke.module_api.bean.ShowFieldItem) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.fn, ((com.yunke.module_api.bean.ShowFieldItem) p5).fn)) {
                        if (this.ft == ((com.yunke.module_api.bean.ShowFieldItem) p5).ft) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.showField, ((com.yunke.module_api.bean.ShowFieldItem) p5).showField)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.options, ((com.yunke.module_api.bean.ShowFieldItem) p5).options)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.v, ((com.yunke.module_api.bean.ShowFieldItem) p5).v)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.t, ((com.yunke.module_api.bean.ShowFieldItem) p5).t)) {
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

    public final String getFn()
    {
        return this.fn;
    }

    public final int getFt()
    {
        return this.ft;
    }

    public final int getId()
    {
        return this.id;
    }

    public final java.util.List getOptions()
    {
        return this.options;
    }

    public final com.yunke.module_api.bean.ShowFieldMeta getShowField()
    {
        return this.showField;
    }

    public final String getT()
    {
        return this.t;
    }

    public final java.util.List getV()
    {
        return this.v;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_11 = (Integer.hashCode(this.id) * 31);
        int v2_8 = this.fn;
        int v3 = 0;
        if (v2_8 != 0) {
            v2_0 = v2_8.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_3;
        int v0_3 = s12.c(this.ft, ((v0_11 + v2_0) * 31), 31);
        int v2_2 = this.showField;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_6 = ((v0_3 + v2_3) * 31);
        int v2_4 = this.options;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_8 = ((v0_6 + v2_5) * 31);
        int v2_6 = this.v;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v0_10 = ((v0_8 + v2_7) * 31);
        String v4_1 = this.t;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_10 + v3);
    }

    public String toString()
    {
        int v2 = this.ft;
        com.yunke.module_api.bean.ShowFieldMeta v3 = this.showField;
        java.util.List v4 = this.options;
        java.util.List v5 = this.v;
        String v9_2 = this.t;
        StringBuilder v0_1 = ax3.t("ShowFieldItem(id=", this.id, ", fn=", this.fn, ", ft=");
        v0_1.append(v2);
        v0_1.append(", showField=");
        v0_1.append(v3);
        v0_1.append(", options=");
        v0_1.append(v4);
        v0_1.append(", v=");
        v0_1.append(v5);
        v0_1.append(", t=");
        return ee.k(v0_1, v9_2, ")");
    }
}
