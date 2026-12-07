package com.yunke.module_auxiliary.http.bean;
public final class DeltaBean implements java.io.Serializable {
    private final String content;
    private final String role;

    public DeltaBean(String p1, String p2)
    {
        this.role = p1;
        this.content = p2;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.DeltaBean copy$default(com.yunke.module_auxiliary.http.bean.DeltaBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.role;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.content;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.role;
    }

    public final String component2()
    {
        return this.content;
    }

    public final com.yunke.module_auxiliary.http.bean.DeltaBean copy(String p2, String p3)
    {
        return new com.yunke.module_auxiliary.http.bean.DeltaBean(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.DeltaBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.module_auxiliary.http.bean.DeltaBean) p5).role)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_auxiliary.http.bean.DeltaBean) p5).content)) {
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

    public final String getRole()
    {
        return this.role;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.role;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2 = this.content;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        return g.m("DeltaBean(role=", this.role, ", content=", this.content, ")");
    }
}
