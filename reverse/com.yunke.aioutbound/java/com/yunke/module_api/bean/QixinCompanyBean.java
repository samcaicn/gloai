package com.yunke.module_api.bean;
public final class QixinCompanyBean implements java.io.Serializable {
    private final String name;

    public QixinCompanyBean()
    {
        this(0, 1, 0);
        return;
    }

    public QixinCompanyBean(String p1)
    {
        this.name = p1;
        return;
    }

    public synthetic QixinCompanyBean(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.QixinCompanyBean copy$default(com.yunke.module_api.bean.QixinCompanyBean p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.name;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.name;
    }

    public final com.yunke.module_api.bean.QixinCompanyBean copy(String p1)
    {
        this = new com.yunke.module_api.bean.QixinCompanyBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.QixinCompanyBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.QixinCompanyBean) p4).name)) {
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

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        int v0_1 = this.name;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        return ee.i("QixinCompanyBean(name=", this.name, ")");
    }
}
