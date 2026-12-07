package com.yunke.module_auxiliary.http.bean;
public final class MetadataBean implements java.io.Serializable {
    private final String company_code;
    private final String conversation_id;
    private final com.yunke.module_auxiliary.http.bean.RagBean rag;
    private final String template_id;

    public MetadataBean(String p2, String p3, com.yunke.module_auxiliary.http.bean.RagBean p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        this.template_id = p2;
        this.company_code = p3;
        this.rag = p4;
        this.conversation_id = p5;
        return;
    }

    public synthetic MetadataBean(String p2, String p3, com.yunke.module_auxiliary.http.bean.RagBean p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.MetadataBean copy$default(com.yunke.module_auxiliary.http.bean.MetadataBean p0, String p1, String p2, com.yunke.module_auxiliary.http.bean.RagBean p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.template_id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.company_code;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.rag;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.conversation_id;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.template_id;
    }

    public final String component2()
    {
        return this.company_code;
    }

    public final com.yunke.module_auxiliary.http.bean.RagBean component3()
    {
        return this.rag;
    }

    public final String component4()
    {
        return this.conversation_id;
    }

    public final com.yunke.module_auxiliary.http.bean.MetadataBean copy(String p2, String p3, com.yunke.module_auxiliary.http.bean.RagBean p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        return new com.yunke.module_auxiliary.http.bean.MetadataBean(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.MetadataBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.template_id, ((com.yunke.module_auxiliary.http.bean.MetadataBean) p5).template_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.module_auxiliary.http.bean.MetadataBean) p5).company_code)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.rag, ((com.yunke.module_auxiliary.http.bean.MetadataBean) p5).rag)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.conversation_id, ((com.yunke.module_auxiliary.http.bean.MetadataBean) p5).conversation_id)) {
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

    public final com.yunke.module_auxiliary.http.bean.RagBean getRag()
    {
        return this.rag;
    }

    public final String getTemplate_id()
    {
        return this.template_id;
    }

    public int hashCode()
    {
        int v0_5;
        int v0_0 = this.template_id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_5 = v0_0.hashCode();
        } else {
            v0_5 = 0;
        }
        String v2_1;
        int v0_1 = androidx.constraintlayout.core.motion.utils.a.d(this.company_code, (v0_5 * 31), 31);
        String v2_0 = this.rag;
        if (v2_0 != null) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v0_3 = ((v0_1 + v2_1) * 31);
        String v2_2 = this.conversation_id;
        if (v2_2 != null) {
            v1 = v2_2.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        com.yunke.module_auxiliary.http.bean.RagBean v2 = this.rag;
        String v3 = this.conversation_id;
        String v0_2 = androidx.constraintlayout.core.motion.utils.a.u("MetadataBean(template_id=", this.template_id, ", company_code=", this.company_code, ", rag=");
        v0_2.append(v2);
        v0_2.append(", conversation_id=");
        v0_2.append(v3);
        v0_2.append(")");
        return v0_2.toString();
    }
}
