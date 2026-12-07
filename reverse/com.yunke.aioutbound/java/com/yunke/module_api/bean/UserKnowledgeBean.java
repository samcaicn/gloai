package com.yunke.module_api.bean;
public final class UserKnowledgeBean implements java.io.Serializable {
    private final java.util.List Documents;
    private final String IndexId;
    private final Integer TotalCount;

    public UserKnowledgeBean(String p1, Integer p2, java.util.List p3)
    {
        this.IndexId = p1;
        this.TotalCount = p2;
        this.Documents = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.UserKnowledgeBean copy$default(com.yunke.module_api.bean.UserKnowledgeBean p0, String p1, Integer p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.IndexId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.TotalCount;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.Documents;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.IndexId;
    }

    public final Integer component2()
    {
        return this.TotalCount;
    }

    public final java.util.List component3()
    {
        return this.Documents;
    }

    public final com.yunke.module_api.bean.UserKnowledgeBean copy(String p1, Integer p2, java.util.List p3)
    {
        this = new com.yunke.module_api.bean.UserKnowledgeBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.UserKnowledgeBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.IndexId, ((com.yunke.module_api.bean.UserKnowledgeBean) p5).IndexId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.TotalCount, ((com.yunke.module_api.bean.UserKnowledgeBean) p5).TotalCount)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.Documents, ((com.yunke.module_api.bean.UserKnowledgeBean) p5).Documents)) {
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

    public final java.util.List getDocuments()
    {
        return this.Documents;
    }

    public final String getIndexId()
    {
        return this.IndexId;
    }

    public final Integer getTotalCount()
    {
        return this.TotalCount;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.IndexId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.TotalCount;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        java.util.List v3_1 = this.Documents;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        String v0_0 = this.IndexId;
        Integer v1 = this.TotalCount;
        String v4_2 = this.Documents;
        StringBuilder v2_1 = new StringBuilder("UserKnowledgeBean(IndexId=");
        v2_1.append(v0_0);
        v2_1.append(", TotalCount=");
        v2_1.append(v1);
        v2_1.append(", Documents=");
        return ax3.r(v2_1, v4_2, ")");
    }
}
