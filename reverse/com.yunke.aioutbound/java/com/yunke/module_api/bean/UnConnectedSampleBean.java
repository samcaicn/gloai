package com.yunke.module_api.bean;
public final class UnConnectedSampleBean implements java.io.Serializable {
    private final int category;
    private final String name;

    public UnConnectedSampleBean(String p1, int p2)
    {
        p1.getClass();
        this.name = p1;
        this.category = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.UnConnectedSampleBean copy$default(com.yunke.module_api.bean.UnConnectedSampleBean p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.category;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.name;
    }

    public final int component2()
    {
        return this.category;
    }

    public final com.yunke.module_api.bean.UnConnectedSampleBean copy(String p1, int p2)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.UnConnectedSampleBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.UnConnectedSampleBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.UnConnectedSampleBean) p5).name)) {
                    if (this.category == ((com.yunke.module_api.bean.UnConnectedSampleBean) p5).category) {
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

    public final int getCategory()
    {
        return this.category;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.category) + (this.name.hashCode() * 31));
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v3_1 = this.category;
        StringBuilder v1_1 = new StringBuilder("UnConnectedSampleBean(name=");
        v1_1.append(v0_0);
        v1_1.append(", category=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
