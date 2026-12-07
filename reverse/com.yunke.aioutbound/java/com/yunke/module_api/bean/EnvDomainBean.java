package com.yunke.module_api.bean;
public final class EnvDomainBean implements java.io.Serializable {
    private final String defaultDomain;
    private final String domain;

    public EnvDomainBean(String p1, String p2)
    {
        this.domain = p1;
        this.defaultDomain = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.EnvDomainBean copy$default(com.yunke.module_api.bean.EnvDomainBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.domain;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.defaultDomain;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.domain;
    }

    public final String component2()
    {
        return this.defaultDomain;
    }

    public final com.yunke.module_api.bean.EnvDomainBean copy(String p1, String p2)
    {
        this = new com.yunke.module_api.bean.EnvDomainBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.EnvDomainBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.domain, ((com.yunke.module_api.bean.EnvDomainBean) p5).domain)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.defaultDomain, ((com.yunke.module_api.bean.EnvDomainBean) p5).defaultDomain)) {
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

    public final String getDefaultDomain()
    {
        return this.defaultDomain;
    }

    public final String getDomain()
    {
        return this.domain;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.domain;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.defaultDomain;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        return s12.k("EnvDomainBean(domain=", this.domain, ", defaultDomain=", this.defaultDomain, ")");
    }
}
