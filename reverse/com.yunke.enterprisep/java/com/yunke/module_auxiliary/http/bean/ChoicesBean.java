package com.yunke.module_auxiliary.http.bean;
public final class ChoicesBean implements java.io.Serializable {
    private final com.yunke.module_auxiliary.http.bean.DeltaBean delta;

    public ChoicesBean(com.yunke.module_auxiliary.http.bean.DeltaBean p1)
    {
        this.delta = p1;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.ChoicesBean copy$default(com.yunke.module_auxiliary.http.bean.ChoicesBean p0, com.yunke.module_auxiliary.http.bean.DeltaBean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.delta;
        }
        return p0.copy(p1);
    }

    public final com.yunke.module_auxiliary.http.bean.DeltaBean component1()
    {
        return this.delta;
    }

    public final com.yunke.module_auxiliary.http.bean.ChoicesBean copy(com.yunke.module_auxiliary.http.bean.DeltaBean p2)
    {
        return new com.yunke.module_auxiliary.http.bean.ChoicesBean(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_auxiliary.http.bean.ChoicesBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.delta, ((com.yunke.module_auxiliary.http.bean.ChoicesBean) p4).delta)) {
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

    public final com.yunke.module_auxiliary.http.bean.DeltaBean getDelta()
    {
        return this.delta;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.delta;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public String toString()
    {
        String v0_0 = this.delta;
        StringBuilder v1_1 = new StringBuilder("ChoicesBean(delta=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
