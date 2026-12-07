package com.yunke.module_auxiliary.bean;
public final class SpeechResultBean implements java.io.Serializable {
    private final Boolean ls;
    private final Integer sc;
    private final Integer sn;
    private final java.util.List ws;

    public SpeechResultBean(Integer p1, Boolean p2, java.util.List p3, Integer p4)
    {
        this.sn = p1;
        this.ls = p2;
        this.ws = p3;
        this.sc = p4;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.bean.SpeechResultBean copy$default(com.yunke.module_auxiliary.bean.SpeechResultBean p0, Integer p1, Boolean p2, java.util.List p3, Integer p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.sn;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.ls;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.ws;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.sc;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final Integer component1()
    {
        return this.sn;
    }

    public final Boolean component2()
    {
        return this.ls;
    }

    public final java.util.List component3()
    {
        return this.ws;
    }

    public final Integer component4()
    {
        return this.sc;
    }

    public final com.yunke.module_auxiliary.bean.SpeechResultBean copy(Integer p2, Boolean p3, java.util.List p4, Integer p5)
    {
        return new com.yunke.module_auxiliary.bean.SpeechResultBean(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.bean.SpeechResultBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sn, ((com.yunke.module_auxiliary.bean.SpeechResultBean) p5).sn)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.ls, ((com.yunke.module_auxiliary.bean.SpeechResultBean) p5).ls)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.ws, ((com.yunke.module_auxiliary.bean.SpeechResultBean) p5).ws)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sc, ((com.yunke.module_auxiliary.bean.SpeechResultBean) p5).sc)) {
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
            return 1;
        }
    }

    public final Boolean getLs()
    {
        return this.ls;
    }

    public final Integer getSc()
    {
        return this.sc;
    }

    public final Integer getSn()
    {
        return this.sn;
    }

    public final java.util.List getWs()
    {
        return this.ws;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.sn;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        Integer v2_0;
        int v0_7 = (v0_6 * 31);
        Integer v2_4 = this.ls;
        if (v2_4 != null) {
            v2_0 = v2_4.hashCode();
        } else {
            v2_0 = 0;
        }
        Integer v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        Integer v2_1 = this.ws;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        Integer v2_3 = this.sc;
        if (v2_3 != null) {
            v1 = v2_3.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        String v0_0 = this.sn;
        Boolean v1 = this.ls;
        java.util.List v2 = this.ws;
        Integer v3 = this.sc;
        StringBuilder v4_1 = new StringBuilder("SpeechResultBean(sn=");
        v4_1.append(v0_0);
        v4_1.append(", ls=");
        v4_1.append(v1);
        v4_1.append(", ws=");
        v4_1.append(v2);
        v4_1.append(", sc=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
