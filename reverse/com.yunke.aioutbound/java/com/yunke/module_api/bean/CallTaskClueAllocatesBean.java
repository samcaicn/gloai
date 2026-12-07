package com.yunke.module_api.bean;
public final class CallTaskClueAllocatesBean implements java.io.Serializable {
    private final int clueType;
    private final int seasType;
    private final String userId;

    public CallTaskClueAllocatesBean(String p1, int p2, int p3)
    {
        p1.getClass();
        this.userId = p1;
        this.seasType = p2;
        this.clueType = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallTaskClueAllocatesBean copy$default(com.yunke.module_api.bean.CallTaskClueAllocatesBean p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.userId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.seasType;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.clueType;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.userId;
    }

    public final int component2()
    {
        return this.seasType;
    }

    public final int component3()
    {
        return this.clueType;
    }

    public final com.yunke.module_api.bean.CallTaskClueAllocatesBean copy(String p1, int p2, int p3)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.CallTaskClueAllocatesBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CallTaskClueAllocatesBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.CallTaskClueAllocatesBean) p5).userId)) {
                    if (this.seasType == ((com.yunke.module_api.bean.CallTaskClueAllocatesBean) p5).seasType) {
                        if (this.clueType == ((com.yunke.module_api.bean.CallTaskClueAllocatesBean) p5).clueType) {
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

    public final int getClueType()
    {
        return this.clueType;
    }

    public final int getSeasType()
    {
        return this.seasType;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.clueType) + s12.c(this.seasType, (this.userId.hashCode() * 31), 31));
    }

    public String toString()
    {
        return ee.j(ec4.h("CallTaskClueAllocatesBean(userId=", this.seasType, this.userId, ", seasType=", ", clueType="), this.clueType, ")");
    }
}
