package com.yunke.auxiliary.http.bean;
public final class ChoicesBean implements java.io.Serializable {
    private final com.yunke.auxiliary.http.bean.DeltaBean delta;

    public ChoicesBean(com.yunke.auxiliary.http.bean.DeltaBean p1)
    {
        this.delta = p1;
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.ChoicesBean copy$default(com.yunke.auxiliary.http.bean.ChoicesBean p0, com.yunke.auxiliary.http.bean.DeltaBean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.delta;
        }
        return p0.copy(p1);
    }

    public final com.yunke.auxiliary.http.bean.DeltaBean component1()
    {
        return this.delta;
    }

    public final com.yunke.auxiliary.http.bean.ChoicesBean copy(com.yunke.auxiliary.http.bean.DeltaBean p2)
    {
        return new com.yunke.auxiliary.http.bean.ChoicesBean(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.auxiliary.http.bean.ChoicesBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.delta, ((com.yunke.auxiliary.http.bean.ChoicesBean) p4).delta)) {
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

    public final com.yunke.auxiliary.http.bean.DeltaBean getDelta()
    {
        return this.delta;
    }

    public int hashCode()
    {
        int v0_0 = this.delta;
        if (v0_0 != 0) {
            return v0_0.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        return new StringBuilder("ChoicesBean(delta=").append(this.delta).append(")").toString();
    }
}
