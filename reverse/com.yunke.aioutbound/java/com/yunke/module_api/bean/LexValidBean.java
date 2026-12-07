package com.yunke.module_api.bean;
public final class LexValidBean implements java.io.Serializable {
    private final String number;
    private final Boolean valid;

    public LexValidBean(Boolean p1, String p2)
    {
        this.valid = p1;
        this.number = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.LexValidBean copy$default(com.yunke.module_api.bean.LexValidBean p0, Boolean p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.valid;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.number;
        }
        return p0.copy(p1, p2);
    }

    public final Boolean component1()
    {
        return this.valid;
    }

    public final String component2()
    {
        return this.number;
    }

    public final com.yunke.module_api.bean.LexValidBean copy(Boolean p1, String p2)
    {
        this = new com.yunke.module_api.bean.LexValidBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.LexValidBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.valid, ((com.yunke.module_api.bean.LexValidBean) p5).valid)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.number, ((com.yunke.module_api.bean.LexValidBean) p5).number)) {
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
            return 1;
        }
    }

    public final String getNumber()
    {
        return this.number;
    }

    public final Boolean getValid()
    {
        return this.valid;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.valid;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.number;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.valid;
        String v3_1 = this.number;
        StringBuilder v1_1 = new StringBuilder("LexValidBean(valid=");
        v1_1.append(v0_0);
        v1_1.append(", number=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
