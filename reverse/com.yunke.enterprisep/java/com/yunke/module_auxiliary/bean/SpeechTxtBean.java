package com.yunke.module_auxiliary.bean;
public final class SpeechTxtBean implements java.io.Serializable {
    private final Integer sc;
    private final String w;

    public SpeechTxtBean(String p1, Integer p2)
    {
        this.w = p1;
        this.sc = p2;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.bean.SpeechTxtBean copy$default(com.yunke.module_auxiliary.bean.SpeechTxtBean p0, String p1, Integer p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.w;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.sc;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.w;
    }

    public final Integer component2()
    {
        return this.sc;
    }

    public final com.yunke.module_auxiliary.bean.SpeechTxtBean copy(String p2, Integer p3)
    {
        return new com.yunke.module_auxiliary.bean.SpeechTxtBean(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.bean.SpeechTxtBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.w, ((com.yunke.module_auxiliary.bean.SpeechTxtBean) p5).w)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sc, ((com.yunke.module_auxiliary.bean.SpeechTxtBean) p5).sc)) {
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
            return 1;
        }
    }

    public final Integer getSc()
    {
        return this.sc;
    }

    public final String getW()
    {
        return this.w;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.w;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        Integer v2 = this.sc;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.w;
        Integer v1 = this.sc;
        StringBuilder v2_1 = new StringBuilder("SpeechTxtBean(w=");
        v2_1.append(v0_0);
        v2_1.append(", sc=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
