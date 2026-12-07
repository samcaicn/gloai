package com.yunke.aioutbound.bean;
public final class RecordTextBean implements java.io.Serializable {
    private final String text;
    private final String title;

    public RecordTextBean(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.title = p1;
        this.text = p2;
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.RecordTextBean copy$default(com.yunke.aioutbound.bean.RecordTextBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.text;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.title;
    }

    public final String component2()
    {
        return this.text;
    }

    public final com.yunke.aioutbound.bean.RecordTextBean copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.aioutbound.bean.RecordTextBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.RecordTextBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.aioutbound.bean.RecordTextBean) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.aioutbound.bean.RecordTextBean) p5).text)) {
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

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        return (this.text.hashCode() + (this.title.hashCode() * 31));
    }

    public String toString()
    {
        return s12.k("RecordTextBean(title=", this.title, ", text=", this.text, ")");
    }
}
