package com.yunke.module_api.bean;
public final class XiaomiPublishAgentBean implements java.io.Serializable {
    private final String applicationId;
    private final String businessUnitId;
    private final String versionId;

    public XiaomiPublishAgentBean()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public XiaomiPublishAgentBean(String p1, String p2, String p3)
    {
        this.businessUnitId = p1;
        this.applicationId = p2;
        this.versionId = p3;
        return;
    }

    public synthetic XiaomiPublishAgentBean(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.module_api.bean.XiaomiPublishAgentBean copy$default(com.yunke.module_api.bean.XiaomiPublishAgentBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.businessUnitId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.applicationId;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.versionId;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.businessUnitId;
    }

    public final String component2()
    {
        return this.applicationId;
    }

    public final String component3()
    {
        return this.versionId;
    }

    public final com.yunke.module_api.bean.XiaomiPublishAgentBean copy(String p1, String p2, String p3)
    {
        this = new com.yunke.module_api.bean.XiaomiPublishAgentBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.XiaomiPublishAgentBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.businessUnitId, ((com.yunke.module_api.bean.XiaomiPublishAgentBean) p5).businessUnitId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.applicationId, ((com.yunke.module_api.bean.XiaomiPublishAgentBean) p5).applicationId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.versionId, ((com.yunke.module_api.bean.XiaomiPublishAgentBean) p5).versionId)) {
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

    public final String getApplicationId()
    {
        return this.applicationId;
    }

    public final String getBusinessUnitId()
    {
        return this.businessUnitId;
    }

    public final String getVersionId()
    {
        return this.versionId;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.businessUnitId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.applicationId;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v3_1 = this.versionId;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        return ee.k(qq0.m("XiaomiPublishAgentBean(businessUnitId=", this.businessUnitId, ", applicationId=", this.applicationId, ", versionId="), this.versionId, ")");
    }
}
