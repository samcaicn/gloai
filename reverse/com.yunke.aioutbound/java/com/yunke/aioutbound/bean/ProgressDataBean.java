package com.yunke.aioutbound.bean;
public final class ProgressDataBean implements java.io.Serializable {
    private boolean isProgress;
    private final int max;
    private final int progress;
    private final String text;
    private final String title;

    public ProgressDataBean(String p1, String p2, int p3, int p4)
    {
        p1.getClass();
        p2.getClass();
        this.title = p1;
        this.text = p2;
        this.progress = p3;
        this.max = p4;
        this.isProgress = 1;
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.ProgressDataBean copy$default(com.yunke.aioutbound.bean.ProgressDataBean p0, String p1, String p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.text;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.progress;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.max;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.title;
    }

    public final String component2()
    {
        return this.text;
    }

    public final int component3()
    {
        return this.progress;
    }

    public final int component4()
    {
        return this.max;
    }

    public final com.yunke.aioutbound.bean.ProgressDataBean copy(String p1, String p2, int p3, int p4)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.aioutbound.bean.ProgressDataBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.ProgressDataBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.aioutbound.bean.ProgressDataBean) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.aioutbound.bean.ProgressDataBean) p5).text)) {
                        if (this.progress == ((com.yunke.aioutbound.bean.ProgressDataBean) p5).progress) {
                            if (this.max == ((com.yunke.aioutbound.bean.ProgressDataBean) p5).max) {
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

    public final int getMax()
    {
        return this.max;
    }

    public final int getProgress()
    {
        return this.progress;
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
        return (Integer.hashCode(this.max) + s12.c(this.progress, ax3.b((this.title.hashCode() * 31), 31, this.text), 31));
    }

    public final boolean isProgress()
    {
        return this.isProgress;
    }

    public final void setProgress(boolean p1)
    {
        this.isProgress = p1;
        return;
    }

    public String toString()
    {
        int v2 = this.progress;
        String v6_3 = this.max;
        StringBuilder v0_1 = qq0.m("ProgressDataBean(title=", this.title, ", text=", this.text, ", progress=");
        v0_1.append(v2);
        v0_1.append(", max=");
        v0_1.append(v6_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
