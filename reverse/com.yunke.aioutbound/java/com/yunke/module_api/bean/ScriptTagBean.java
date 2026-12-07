package com.yunke.module_api.bean;
public final class ScriptTagBean implements java.io.Serializable {
    private final long id;
    private final String name;

    public ScriptTagBean(long p1, String p3)
    {
        p3.getClass();
        this.id = p1;
        this.name = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.ScriptTagBean copy$default(com.yunke.module_api.bean.ScriptTagBean p0, long p1, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p3 = p0.name;
        }
        return p0.copy(p1, p3);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final com.yunke.module_api.bean.ScriptTagBean copy(long p1, String p3)
    {
        p3.getClass();
        this = new com.yunke.module_api.bean.ScriptTagBean;
        this(p1, p3);
        return this;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.ScriptTagBean)) {
                if (this.id == ((com.yunke.module_api.bean.ScriptTagBean) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.ScriptTagBean) p8).name)) {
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

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return (this.name.hashCode() + (Long.hashCode(this.id) * 31));
    }

    public String toString()
    {
        String v4_2 = s12.n(this.id, "ScriptTagBean(id=", ", name=", this.name);
        v4_2.append(")");
        return v4_2.toString();
    }
}
