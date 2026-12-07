package com.yunke.module_api.bean;
public final class IndustryInfo implements java.io.Serializable {
    private final String industryId;
    private final String industryName;
    private final java.util.List level1Scenes;

    public IndustryInfo(String p1, String p2, java.util.List p3)
    {
        this.industryId = p1;
        this.industryName = p2;
        this.level1Scenes = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.IndustryInfo copy$default(com.yunke.module_api.bean.IndustryInfo p0, String p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.industryId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.industryName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.level1Scenes;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.industryId;
    }

    public final String component2()
    {
        return this.industryName;
    }

    public final java.util.List component3()
    {
        return this.level1Scenes;
    }

    public final com.yunke.module_api.bean.IndustryInfo copy(String p1, String p2, java.util.List p3)
    {
        this = new com.yunke.module_api.bean.IndustryInfo;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.IndustryInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.industryId, ((com.yunke.module_api.bean.IndustryInfo) p5).industryId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.industryName, ((com.yunke.module_api.bean.IndustryInfo) p5).industryName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.level1Scenes, ((com.yunke.module_api.bean.IndustryInfo) p5).level1Scenes)) {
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

    public final String getIndustryId()
    {
        return this.industryId;
    }

    public final String getIndustryName()
    {
        return this.industryName;
    }

    public final java.util.List getLevel1Scenes()
    {
        return this.level1Scenes;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.industryId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.industryName;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        java.util.List v3_1 = this.level1Scenes;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        return ax3.r(qq0.m("IndustryInfo(industryId=", this.industryId, ", industryName=", this.industryName, ", level1Scenes="), this.level1Scenes, ")");
    }
}
