package com.yunke.module_api.bean;
public final class TrainStatusBean implements java.io.Serializable {
    private final int status;

    public TrainStatusBean(int p1)
    {
        this.status = p1;
        return;
    }

    public static synthetic com.yunke.module_api.bean.TrainStatusBean copy$default(com.yunke.module_api.bean.TrainStatusBean p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.status;
        }
        return p0.copy(p1);
    }

    public final int component1()
    {
        return this.status;
    }

    public final com.yunke.module_api.bean.TrainStatusBean copy(int p1)
    {
        this = new com.yunke.module_api.bean.TrainStatusBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.TrainStatusBean)) {
                if (this.status == ((com.yunke.module_api.bean.TrainStatusBean) p4).status) {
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

    public final int getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        return Integer.hashCode(this.status);
    }

    public String toString()
    {
        return qq0.f(this.status, "TrainStatusBean(status=", ")");
    }
}
