package com.yunke.lib_speech.bean;
public final class TextBean implements java.io.Serializable {
    private final String text;

    public TextBean(String p1)
    {
        this.text = p1;
        return;
    }

    public static synthetic com.yunke.lib_speech.bean.TextBean copy$default(com.yunke.lib_speech.bean.TextBean p0, String p1, int p2, Object p3)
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

    public final com.yunke.lib_speech.bean.TextBean copy(String p1)
    {
        this = new com.yunke.lib_speech.bean.TextBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_speech.bean.TextBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.lib_speech.bean.TextBean) p4).text)) {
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
        int v0_1 = this.text;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        return ee.i("TextBean(text=", this.text, ")");
    }
}
