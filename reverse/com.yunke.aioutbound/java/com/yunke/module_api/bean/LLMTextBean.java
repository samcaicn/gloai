package com.yunke.module_api.bean;
public final class LLMTextBean implements java.io.Serializable {
    private final String textId;
    private final String textName;
    private final java.util.List textSegs;

    public LLMTextBean(String p1, String p2, java.util.List p3)
    {
        p3.getClass();
        this.textId = p1;
        this.textName = p2;
        this.textSegs = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.LLMTextBean copy$default(com.yunke.module_api.bean.LLMTextBean p0, String p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.textId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.textName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.textSegs;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.textId;
    }

    public final String component2()
    {
        return this.textName;
    }

    public final java.util.List component3()
    {
        return this.textSegs;
    }

    public final com.yunke.module_api.bean.LLMTextBean copy(String p1, String p2, java.util.List p3)
    {
        p3.getClass();
        this = new com.yunke.module_api.bean.LLMTextBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.LLMTextBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.textId, ((com.yunke.module_api.bean.LLMTextBean) p5).textId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.textName, ((com.yunke.module_api.bean.LLMTextBean) p5).textName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.textSegs, ((com.yunke.module_api.bean.LLMTextBean) p5).textSegs)) {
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
            return 1;
        }
    }

    public final String getTextId()
    {
        return this.textId;
    }

    public final String getTextName()
    {
        return this.textName;
    }

    public final java.util.List getTextSegs()
    {
        return this.textSegs;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.textId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        int v0_4 = (v0_3 * 31);
        String v2 = this.textName;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (this.textSegs.hashCode() + ((v0_4 + v1) * 31));
    }

    public String toString()
    {
        return ax3.r(qq0.m("LLMTextBean(textId=", this.textId, ", textName=", this.textName, ", textSegs="), this.textSegs, ")");
    }
}
