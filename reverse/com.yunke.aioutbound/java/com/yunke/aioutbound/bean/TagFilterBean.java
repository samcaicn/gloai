package com.yunke.aioutbound.bean;
public final class TagFilterBean implements java.io.Serializable {
    private boolean isSelect;
    private final String text;

    public TagFilterBean(String p1, boolean p2)
    {
        p1.getClass();
        this.text = p1;
        this.isSelect = p2;
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.TagFilterBean copy$default(com.yunke.aioutbound.bean.TagFilterBean p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.text;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.isSelect;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.text;
    }

    public final boolean component2()
    {
        return this.isSelect;
    }

    public final com.yunke.aioutbound.bean.TagFilterBean copy(String p1, boolean p2)
    {
        p1.getClass();
        this = new com.yunke.aioutbound.bean.TagFilterBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.TagFilterBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.aioutbound.bean.TagFilterBean) p5).text)) {
                    if (this.isSelect == ((com.yunke.aioutbound.bean.TagFilterBean) p5).isSelect) {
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

    public final String getText()
    {
        return this.text;
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.isSelect) + (this.text.hashCode() * 31));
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
        String v0_0 = this.text;
        String v3_1 = this.isSelect;
        StringBuilder v1_1 = new StringBuilder("TagFilterBean(text=");
        v1_1.append(v0_0);
        v1_1.append(", isSelect=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
