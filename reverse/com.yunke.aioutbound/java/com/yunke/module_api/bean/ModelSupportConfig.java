package com.yunke.module_api.bean;
public final class ModelSupportConfig {
    private final boolean bairongModelSupport;
    private final boolean publicModelSupport;

    public ModelSupportConfig(boolean p1, boolean p2)
    {
        this.bairongModelSupport = p1;
        this.publicModelSupport = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.ModelSupportConfig copy$default(com.yunke.module_api.bean.ModelSupportConfig p0, boolean p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.bairongModelSupport;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.publicModelSupport;
        }
        return p0.copy(p1, p2);
    }

    public final boolean component1()
    {
        return this.bairongModelSupport;
    }

    public final boolean component2()
    {
        return this.publicModelSupport;
    }

    public final com.yunke.module_api.bean.ModelSupportConfig copy(boolean p1, boolean p2)
    {
        this = new com.yunke.module_api.bean.ModelSupportConfig;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.ModelSupportConfig)) {
                if (this.bairongModelSupport == ((com.yunke.module_api.bean.ModelSupportConfig) p5).bairongModelSupport) {
                    if (this.publicModelSupport == ((com.yunke.module_api.bean.ModelSupportConfig) p5).publicModelSupport) {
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

    public final boolean getBairongModelSupport()
    {
        return this.bairongModelSupport;
    }

    public final boolean getPublicModelSupport()
    {
        return this.publicModelSupport;
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.publicModelSupport) + (Boolean.hashCode(this.bairongModelSupport) * 31));
    }

    public String toString()
    {
        String v0_0 = this.bairongModelSupport;
        String v3_1 = this.publicModelSupport;
        StringBuilder v1_1 = new StringBuilder("ModelSupportConfig(bairongModelSupport=");
        v1_1.append(v0_0);
        v1_1.append(", publicModelSupport=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
