package com.yunke.module_auxiliary.bean;
public final class ByteTextBean implements java.io.Serializable {
    private final Integer confidence;
    private final String text;

    public ByteTextBean(Integer p1, String p2)
    {
        this.confidence = p1;
        this.text = p2;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.bean.ByteTextBean copy$default(com.yunke.module_auxiliary.bean.ByteTextBean p0, Integer p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.confidence;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.text;
        }
        return p0.copy(p1, p2);
    }

    public final Integer component1()
    {
        return this.confidence;
    }

    public final String component2()
    {
        return this.text;
    }

    public final com.yunke.module_auxiliary.bean.ByteTextBean copy(Integer p2, String p3)
    {
        return new com.yunke.module_auxiliary.bean.ByteTextBean(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.bean.ByteTextBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.confidence, ((com.yunke.module_auxiliary.bean.ByteTextBean) p5).confidence)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.module_auxiliary.bean.ByteTextBean) p5).text)) {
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

    public final Integer getConfidence()
    {
        return this.confidence;
    }

    public final String getText()
    {
        return this.text;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.confidence;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2 = this.text;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.confidence;
        String v1 = this.text;
        StringBuilder v2_1 = new StringBuilder("ByteTextBean(confidence=");
        v2_1.append(v0_0);
        v2_1.append(", text=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
