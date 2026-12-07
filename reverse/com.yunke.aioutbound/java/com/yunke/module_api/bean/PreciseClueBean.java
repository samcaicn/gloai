package com.yunke.module_api.bean;
public final class PreciseClueBean implements java.io.Serializable {
    private final java.util.Map basicInfo;
    private final String etag;
    private final com.yunke.module_api.bean.IndustryInfo industry;

    public PreciseClueBean(String p1, java.util.Map p2, com.yunke.module_api.bean.IndustryInfo p3)
    {
        this.etag = p1;
        this.basicInfo = p2;
        this.industry = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.PreciseClueBean copy$default(com.yunke.module_api.bean.PreciseClueBean p0, String p1, java.util.Map p2, com.yunke.module_api.bean.IndustryInfo p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.etag;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.basicInfo;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.industry;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.etag;
    }

    public final java.util.Map component2()
    {
        return this.basicInfo;
    }

    public final com.yunke.module_api.bean.IndustryInfo component3()
    {
        return this.industry;
    }

    public final com.yunke.module_api.bean.PreciseClueBean copy(String p1, java.util.Map p2, com.yunke.module_api.bean.IndustryInfo p3)
    {
        this = new com.yunke.module_api.bean.PreciseClueBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.PreciseClueBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.etag, ((com.yunke.module_api.bean.PreciseClueBean) p5).etag)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.basicInfo, ((com.yunke.module_api.bean.PreciseClueBean) p5).basicInfo)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.industry, ((com.yunke.module_api.bean.PreciseClueBean) p5).industry)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final java.util.Map getBasicInfo()
    {
        return this.basicInfo;
    }

    public final String getEtag()
    {
        return this.etag;
    }

    public final com.yunke.module_api.bean.IndustryInfo getIndustry()
    {
        return this.industry;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.etag;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.basicInfo;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        com.yunke.module_api.bean.IndustryInfo v3_1 = this.industry;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        String v0_0 = this.etag;
        java.util.Map v1 = this.basicInfo;
        String v4_3 = this.industry;
        StringBuilder v2_1 = new StringBuilder("PreciseClueBean(etag=");
        v2_1.append(v0_0);
        v2_1.append(", basicInfo=");
        v2_1.append(v1);
        v2_1.append(", industry=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
