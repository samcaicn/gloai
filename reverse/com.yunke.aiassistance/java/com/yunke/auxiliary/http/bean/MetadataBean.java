package com.yunke.auxiliary.http.bean;
public final class MetadataBean implements java.io.Serializable {
    private final String company_code;
    private final String conversation_id;
    private final com.yunke.auxiliary.http.bean.RagBean rag;

    public MetadataBean(String p2, com.yunke.auxiliary.http.bean.RagBean p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        this.company_code = p2;
        this.rag = p3;
        this.conversation_id = p4;
        return;
    }

    public synthetic MetadataBean(String p2, com.yunke.auxiliary.http.bean.RagBean p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.MetadataBean copy$default(com.yunke.auxiliary.http.bean.MetadataBean p0, String p1, com.yunke.auxiliary.http.bean.RagBean p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.company_code;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.rag;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.conversation_id;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.company_code;
    }

    public final com.yunke.auxiliary.http.bean.RagBean component2()
    {
        return this.rag;
    }

    public final String component3()
    {
        return this.conversation_id;
    }

    public final com.yunke.auxiliary.http.bean.MetadataBean copy(String p2, com.yunke.auxiliary.http.bean.RagBean p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        return new com.yunke.auxiliary.http.bean.MetadataBean(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.auxiliary.http.bean.MetadataBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.auxiliary.http.bean.MetadataBean) p5).company_code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.rag, ((com.yunke.auxiliary.http.bean.MetadataBean) p5).rag)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.conversation_id, ((com.yunke.auxiliary.http.bean.MetadataBean) p5).conversation_id)) {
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

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getConversation_id()
    {
        return this.conversation_id;
    }

    public final com.yunke.auxiliary.http.bean.RagBean getRag()
    {
        return this.rag;
    }

    public int hashCode()
    {
        String v1_2;
        int v0_5 = (this.company_code.hashCode() * 31);
        String v1_1 = this.rag;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_2 = ((v0_5 + v1_2) * 31);
        String v1_0 = this.conversation_id;
        if (v1_0 != null) {
            v2 = v1_0.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        return new StringBuilder("MetadataBean(company_code=").append(this.company_code).append(", rag=").append(this.rag).append(", conversation_id=").append(this.conversation_id).append(")").toString();
    }
}
