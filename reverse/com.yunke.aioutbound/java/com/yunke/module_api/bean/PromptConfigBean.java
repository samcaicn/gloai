package com.yunke.module_api.bean;
public final class PromptConfigBean implements java.io.Serializable {
    private final Integer companyKnowledgeSwitch;
    private final Integer companyUnifiedSwitch;
    private final int status;

    public PromptConfigBean(int p1, Integer p2, Integer p3)
    {
        this.status = p1;
        this.companyKnowledgeSwitch = p2;
        this.companyUnifiedSwitch = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.PromptConfigBean copy$default(com.yunke.module_api.bean.PromptConfigBean p0, int p1, Integer p2, Integer p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.status;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.companyKnowledgeSwitch;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.companyUnifiedSwitch;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.status;
    }

    public final Integer component2()
    {
        return this.companyKnowledgeSwitch;
    }

    public final Integer component3()
    {
        return this.companyUnifiedSwitch;
    }

    public final com.yunke.module_api.bean.PromptConfigBean copy(int p1, Integer p2, Integer p3)
    {
        this = new com.yunke.module_api.bean.PromptConfigBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.PromptConfigBean)) {
                if (this.status == ((com.yunke.module_api.bean.PromptConfigBean) p5).status) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyKnowledgeSwitch, ((com.yunke.module_api.bean.PromptConfigBean) p5).companyKnowledgeSwitch)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyUnifiedSwitch, ((com.yunke.module_api.bean.PromptConfigBean) p5).companyUnifiedSwitch)) {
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

    public final Integer getCompanyKnowledgeSwitch()
    {
        return this.companyKnowledgeSwitch;
    }

    public final Integer getCompanyUnifiedSwitch()
    {
        return this.companyUnifiedSwitch;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        int v1_1;
        int v0_5 = (Integer.hashCode(this.status) * 31);
        int v1_0 = this.companyKnowledgeSwitch;
        int v2 = 0;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_2 = ((v0_5 + v1_1) * 31);
        Integer v3_1 = this.companyUnifiedSwitch;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        String v0_0 = this.status;
        Integer v1 = this.companyKnowledgeSwitch;
        String v4_3 = this.companyUnifiedSwitch;
        StringBuilder v2_1 = new StringBuilder("PromptConfigBean(status=");
        v2_1.append(v0_0);
        v2_1.append(", companyKnowledgeSwitch=");
        v2_1.append(v1);
        v2_1.append(", companyUnifiedSwitch=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
