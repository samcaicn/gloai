package com.yunke.module_api.bean;
public final class CheckPhoneBean implements java.io.Serializable {
    private final int exist;

    public CheckPhoneBean(int p1)
    {
        this.exist = p1;
        return;
    }

    public static synthetic com.yunke.module_api.bean.CheckPhoneBean copy$default(com.yunke.module_api.bean.CheckPhoneBean p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.exist;
        }
        return p0.copy(p1);
    }

    public final int component1()
    {
        return this.exist;
    }

    public final com.yunke.module_api.bean.CheckPhoneBean copy(int p1)
    {
        this = new com.yunke.module_api.bean.CheckPhoneBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.CheckPhoneBean)) {
                if (this.exist == ((com.yunke.module_api.bean.CheckPhoneBean) p4).exist) {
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

    public final int getExist()
    {
        return this.exist;
    }

    public int hashCode()
    {
        return Integer.hashCode(this.exist);
    }

    public String toString()
    {
        return qq0.f(this.exist, "CheckPhoneBean(exist=", ")");
    }
}
