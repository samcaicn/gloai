package com.yunke.module_api.bean;
public final class AgentConfigBean implements java.io.Serializable {
    private final String greeting;

    public AgentConfigBean(String p1)
    {
        p1.getClass();
        this.greeting = p1;
        return;
    }

    public static synthetic com.yunke.module_api.bean.AgentConfigBean copy$default(com.yunke.module_api.bean.AgentConfigBean p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.greeting;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.greeting;
    }

    public final com.yunke.module_api.bean.AgentConfigBean copy(String p1)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.AgentConfigBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.AgentConfigBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.greeting, ((com.yunke.module_api.bean.AgentConfigBean) p4).greeting)) {
                    return 1;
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

    public int hashCode()
    {
        return this.greeting.hashCode();
    }

    public String toString()
    {
        return ee.i("AgentConfigBean(greeting=", this.greeting, ")");
    }
}
