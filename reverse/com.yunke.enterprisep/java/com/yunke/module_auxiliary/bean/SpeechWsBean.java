package com.yunke.module_auxiliary.bean;
public final class SpeechWsBean implements java.io.Serializable {
    private final Integer bg;
    private final java.util.List cw;
    private final String slot;

    public SpeechWsBean(Integer p1, java.util.List p2, String p3)
    {
        this.bg = p1;
        this.cw = p2;
        this.slot = p3;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.bean.SpeechWsBean copy$default(com.yunke.module_auxiliary.bean.SpeechWsBean p0, Integer p1, java.util.List p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.bg;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.cw;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.slot;
        }
        return p0.copy(p1, p2, p3);
    }

    public final Integer component1()
    {
        return this.bg;
    }

    public final java.util.List component2()
    {
        return this.cw;
    }

    public final String component3()
    {
        return this.slot;
    }

    public final com.yunke.module_auxiliary.bean.SpeechWsBean copy(Integer p2, java.util.List p3, String p4)
    {
        return new com.yunke.module_auxiliary.bean.SpeechWsBean(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.bean.SpeechWsBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.bg, ((com.yunke.module_auxiliary.bean.SpeechWsBean) p5).bg)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.cw, ((com.yunke.module_auxiliary.bean.SpeechWsBean) p5).cw)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.slot, ((com.yunke.module_auxiliary.bean.SpeechWsBean) p5).slot)) {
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
            return 1;
        }
    }

    public final Integer getBg()
    {
        return this.bg;
    }

    public final java.util.List getCw()
    {
        return this.cw;
    }

    public final String getSlot()
    {
        return this.slot;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.bg;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        String v2_0;
        int v0_5 = (v0_4 * 31);
        String v2_2 = this.cw;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v2_1 = this.slot;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        String v0_0 = this.bg;
        java.util.List v1 = this.cw;
        String v2 = this.slot;
        StringBuilder v3_1 = new StringBuilder("SpeechWsBean(bg=");
        v3_1.append(v0_0);
        v3_1.append(", cw=");
        v3_1.append(v1);
        v3_1.append(", slot=");
        return g.q(v3_1, v2, ")");
    }
}
