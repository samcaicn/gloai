package com.yunke.module_api.bean;
public final class KhbResult$Success extends com.yunke.module_api.bean.KhbResult {
    private final Object data;

    public KhbResult$Success(Object p2)
    {
        super(0);
        super.data = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.KhbResult$Success copy$default(com.yunke.module_api.bean.KhbResult$Success p0, Object p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.data;
        }
        return p0.copy(p1);
    }

    public final Object component1()
    {
        return this.data;
    }

    public final com.yunke.module_api.bean.KhbResult$Success copy(Object p1)
    {
        this = new com.yunke.module_api.bean.KhbResult$Success;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.KhbResult$Success)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.module_api.bean.KhbResult$Success) p4).data)) {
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

    public final Object getData()
    {
        return this.data;
    }

    public int hashCode()
    {
        int v0_1 = this.data;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        return s12.g(this.data, "Success(data=", ")");
    }
}
