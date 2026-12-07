package com.yunke.module_api.bean;
public final class UnConnectedResultBean implements java.io.Serializable {
    private final com.yunke.module_api.bean.UnConnectedSampleBean sample;
    private final String type;

    public UnConnectedResultBean(String p1, com.yunke.module_api.bean.UnConnectedSampleBean p2)
    {
        p1.getClass();
        this.type = p1;
        this.sample = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.UnConnectedResultBean copy$default(com.yunke.module_api.bean.UnConnectedResultBean p0, String p1, com.yunke.module_api.bean.UnConnectedSampleBean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.sample;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.type;
    }

    public final com.yunke.module_api.bean.UnConnectedSampleBean component2()
    {
        return this.sample;
    }

    public final com.yunke.module_api.bean.UnConnectedResultBean copy(String p1, com.yunke.module_api.bean.UnConnectedSampleBean p2)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.UnConnectedResultBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.UnConnectedResultBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.module_api.bean.UnConnectedResultBean) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sample, ((com.yunke.module_api.bean.UnConnectedResultBean) p5).sample)) {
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

    public final com.yunke.module_api.bean.UnConnectedSampleBean getSample()
    {
        return this.sample;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (this.type.hashCode() * 31);
        int v1_1 = this.sample;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public String toString()
    {
        String v0_0 = this.type;
        String v3_1 = this.sample;
        StringBuilder v1_1 = new StringBuilder("UnConnectedResultBean(type=");
        v1_1.append(v0_0);
        v1_1.append(", sample=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
