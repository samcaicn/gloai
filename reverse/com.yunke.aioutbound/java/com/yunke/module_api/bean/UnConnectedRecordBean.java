package com.yunke.module_api.bean;
public final class UnConnectedRecordBean implements java.io.Serializable {
    private final com.yunke.module_api.bean.UnConnectedResultBean result;
    private final String status;

    public UnConnectedRecordBean(String p1, com.yunke.module_api.bean.UnConnectedResultBean p2)
    {
        p1.getClass();
        this.status = p1;
        this.result = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.UnConnectedRecordBean copy$default(com.yunke.module_api.bean.UnConnectedRecordBean p0, String p1, com.yunke.module_api.bean.UnConnectedResultBean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.status;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.result;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.status;
    }

    public final com.yunke.module_api.bean.UnConnectedResultBean component2()
    {
        return this.result;
    }

    public final com.yunke.module_api.bean.UnConnectedRecordBean copy(String p1, com.yunke.module_api.bean.UnConnectedResultBean p2)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.UnConnectedRecordBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.UnConnectedRecordBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.module_api.bean.UnConnectedRecordBean) p5).status)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.result, ((com.yunke.module_api.bean.UnConnectedRecordBean) p5).result)) {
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

    public final com.yunke.module_api.bean.UnConnectedResultBean getResult()
    {
        return this.result;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (this.status.hashCode() * 31);
        int v1_1 = this.result;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public String toString()
    {
        String v0_0 = this.status;
        String v3_1 = this.result;
        StringBuilder v1_1 = new StringBuilder("UnConnectedRecordBean(status=");
        v1_1.append(v0_0);
        v1_1.append(", result=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
