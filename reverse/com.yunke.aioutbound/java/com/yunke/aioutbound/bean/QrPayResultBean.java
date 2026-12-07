package com.yunke.aioutbound.bean;
public final class QrPayResultBean {
    private final String amountYuan;
    private final boolean success;

    public QrPayResultBean(boolean p1, String p2)
    {
        this.success = p1;
        this.amountYuan = p2;
        return;
    }

    public synthetic QrPayResultBean(boolean p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.QrPayResultBean copy$default(com.yunke.aioutbound.bean.QrPayResultBean p0, boolean p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.success;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.amountYuan;
        }
        return p0.copy(p1, p2);
    }

    public final boolean component1()
    {
        return this.success;
    }

    public final String component2()
    {
        return this.amountYuan;
    }

    public final com.yunke.aioutbound.bean.QrPayResultBean copy(boolean p1, String p2)
    {
        this = new com.yunke.aioutbound.bean.QrPayResultBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.QrPayResultBean)) {
                if (this.success == ((com.yunke.aioutbound.bean.QrPayResultBean) p5).success) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.amountYuan, ((com.yunke.aioutbound.bean.QrPayResultBean) p5).amountYuan)) {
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

    public final String getAmountYuan()
    {
        return this.amountYuan;
    }

    public final boolean getSuccess()
    {
        return this.success;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (Boolean.hashCode(this.success) * 31);
        int v1_1 = this.amountYuan;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public String toString()
    {
        String v0_0 = this.success;
        String v3_1 = this.amountYuan;
        StringBuilder v1_1 = new StringBuilder("QrPayResultBean(success=");
        v1_1.append(v0_0);
        v1_1.append(", amountYuan=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
