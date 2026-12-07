package com.yunke.module_api.bean;
public final class ScriptBean implements java.io.Serializable {
    private final long id;
    private final String scriptId;

    public ScriptBean(long p1, String p3)
    {
        this.id = p1;
        this.scriptId = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.ScriptBean copy$default(com.yunke.module_api.bean.ScriptBean p0, long p1, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p3 = p0.scriptId;
        }
        return p0.copy(p1, p3);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.scriptId;
    }

    public final com.yunke.module_api.bean.ScriptBean copy(long p1, String p3)
    {
        this = new com.yunke.module_api.bean.ScriptBean;
        this(p1, p3);
        return this;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.ScriptBean)) {
                if (this.id == ((com.yunke.module_api.bean.ScriptBean) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.scriptId, ((com.yunke.module_api.bean.ScriptBean) p8).scriptId)) {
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

    public final long getId()
    {
        return this.id;
    }

    public final String getScriptId()
    {
        return this.scriptId;
    }

    public int hashCode()
    {
        int v2_2;
        int v0_2 = (Long.hashCode(this.id) * 31);
        int v2_1 = this.scriptId;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        return (v0_2 + v2_2);
    }

    public String toString()
    {
        String v4_2 = s12.n(this.id, "ScriptBean(id=", ", scriptId=", this.scriptId);
        v4_2.append(")");
        return v4_2.toString();
    }
}
