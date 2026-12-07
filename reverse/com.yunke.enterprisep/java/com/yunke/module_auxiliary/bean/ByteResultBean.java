package com.yunke.module_auxiliary.bean;
public final class ByteResultBean implements java.io.Serializable {
    private final Integer code;
    private final String message;
    private final java.util.List result;

    public ByteResultBean(Integer p2, String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "result");
        this.code = p2;
        this.message = p3;
        this.result = p4;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.bean.ByteResultBean copy$default(com.yunke.module_auxiliary.bean.ByteResultBean p0, Integer p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.message;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.result;
        }
        return p0.copy(p1, p2, p3);
    }

    public final Integer component1()
    {
        return this.code;
    }

    public final String component2()
    {
        return this.message;
    }

    public final java.util.List component3()
    {
        return this.result;
    }

    public final com.yunke.module_auxiliary.bean.ByteResultBean copy(Integer p2, String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "result");
        return new com.yunke.module_auxiliary.bean.ByteResultBean(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.bean.ByteResultBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.module_auxiliary.bean.ByteResultBean) p5).code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_auxiliary.bean.ByteResultBean) p5).message)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.result, ((com.yunke.module_auxiliary.bean.ByteResultBean) p5).result)) {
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

    public final Integer getCode()
    {
        return this.code;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final java.util.List getResult()
    {
        return this.result;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.code;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        int v0_4 = (v0_3 * 31);
        String v2 = this.message;
        if (v2 != null) {
            v1_0 = v2.hashCode();
        }
        return (this.result.hashCode() + ((v0_4 + v1_0) * 31));
    }

    public String toString()
    {
        String v0_0 = this.code;
        String v1 = this.message;
        java.util.List v2 = this.result;
        StringBuilder v3_1 = new StringBuilder("ByteResultBean(code=");
        v3_1.append(v0_0);
        v3_1.append(", message=");
        v3_1.append(v1);
        v3_1.append(", result=");
        return g.r(v3_1, v2, ")");
    }
}
