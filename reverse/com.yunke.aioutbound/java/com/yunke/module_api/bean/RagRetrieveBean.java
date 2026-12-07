package com.yunke.module_api.bean;
public final class RagRetrieveBean implements java.io.Serializable {
    private final String content;
    private final String title;

    public RagRetrieveBean(String p1, String p2)
    {
        this.title = p1;
        this.content = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.RagRetrieveBean copy$default(com.yunke.module_api.bean.RagRetrieveBean p0, String p1, String p2, int p3, Object p4)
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

    public final com.yunke.module_api.bean.RagRetrieveBean copy(String p1, String p2)
    {
        this = new com.yunke.module_api.bean.RagRetrieveBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.RagRetrieveBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.module_api.bean.RagRetrieveBean) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_api.bean.RagRetrieveBean) p5).content)) {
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
        int v0_2;
        int v0_0 = this.title;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.content;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        return s12.k("RagRetrieveBean(title=", this.title, ", content=", this.content, ")");
    }
}
