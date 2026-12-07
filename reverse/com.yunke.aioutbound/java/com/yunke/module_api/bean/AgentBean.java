package com.yunke.module_api.bean;
public final class AgentBean implements java.io.Serializable {
    private final String greeting;
    private final String instructions;
    private final String knowledgeBaseContent;

    public AgentBean(String p1, String p2, String p3)
    {
        p3.getClass();
        this.instructions = p1;
        this.greeting = p2;
        this.knowledgeBaseContent = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.AgentBean copy$default(com.yunke.module_api.bean.AgentBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.instructions;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.greeting;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.knowledgeBaseContent;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.instructions;
    }

    public final String component2()
    {
        return this.greeting;
    }

    public final String component3()
    {
        return this.knowledgeBaseContent;
    }

    public final com.yunke.module_api.bean.AgentBean copy(String p1, String p2, String p3)
    {
        p3.getClass();
        this = new com.yunke.module_api.bean.AgentBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.AgentBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.instructions, ((com.yunke.module_api.bean.AgentBean) p5).instructions)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.greeting, ((com.yunke.module_api.bean.AgentBean) p5).greeting)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.knowledgeBaseContent, ((com.yunke.module_api.bean.AgentBean) p5).knowledgeBaseContent)) {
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

    public final String getGreeting()
    {
        return this.greeting;
    }

    public final String getInstructions()
    {
        return this.instructions;
    }

    public final String getKnowledgeBaseContent()
    {
        return this.knowledgeBaseContent;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.instructions;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        int v0_4 = (v0_3 * 31);
        String v2 = this.greeting;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (this.knowledgeBaseContent.hashCode() + ((v0_4 + v1) * 31));
    }

    public String toString()
    {
        return ee.k(qq0.m("AgentBean(instructions=", this.instructions, ", greeting=", this.greeting, ", knowledgeBaseContent="), this.knowledgeBaseContent, ")");
    }
}
