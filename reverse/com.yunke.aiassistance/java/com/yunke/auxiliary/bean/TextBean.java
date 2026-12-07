package com.yunke.auxiliary.bean;
public final class TextBean implements java.io.Serializable {
    private final String text;

    public TextBean(String p1)
    {
        this.text = p1;
        return;
    }

    public static synthetic com.yunke.auxiliary.bean.TextBean copy$default(com.yunke.auxiliary.bean.TextBean p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.text;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.text;
    }

    public final com.yunke.auxiliary.bean.TextBean copy(String p2)
    {
        return new com.yunke.auxiliary.bean.TextBean(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.auxiliary.bean.TextBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.auxiliary.bean.TextBean) p4).text)) {
                    return 1;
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

    public final String getText()
    {
        return this.text;
    }

    public int hashCode()
    {
        int v0_0 = this.text;
        if (v0_0 != 0) {
            return v0_0.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        return new StringBuilder("TextBean(text=").append(this.text).append(")").toString();
    }
}
