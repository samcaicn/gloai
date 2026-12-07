package com.yunke.lib_call.window.idle;
public final class IdleDataBean implements java.io.Serializable {
    private String content;
    private final String title;

    public IdleDataBean(String p1, String p2)
    {
        p1.getClass();
        this.title = p1;
        this.content = p2;
        return;
    }

    public static synthetic com.yunke.lib_call.window.idle.IdleDataBean copy$default(com.yunke.lib_call.window.idle.IdleDataBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.content;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.title;
    }

    public final String component2()
    {
        return this.content;
    }

    public final com.yunke.lib_call.window.idle.IdleDataBean copy(String p1, String p2)
    {
        p1.getClass();
        this = new com.yunke.lib_call.window.idle.IdleDataBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.window.idle.IdleDataBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.lib_call.window.idle.IdleDataBean) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.lib_call.window.idle.IdleDataBean) p5).content)) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (this.title.hashCode() * 31);
        int v1_1 = this.content;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public final void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public String toString()
    {
        return s12.k("IdleDataBean(title=", this.title, ", content=", this.content, ")");
    }
}
