package com.yunke.module_api.bean;
public final class CheckBalanceBean implements java.io.Serializable {
    private final boolean isCall;
    private final String msg;
    private final Integer remainingMinutes;

    public CheckBalanceBean(boolean p1, String p2, Integer p3)
    {
        p2.getClass();
        this.isCall = p1;
        this.msg = p2;
        this.remainingMinutes = p3;
        return;
    }

    public synthetic CheckBalanceBean(boolean p1, String p2, Integer p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CheckBalanceBean copy$default(com.yunke.module_api.bean.CheckBalanceBean p0, boolean p1, String p2, Integer p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.isCall;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.msg;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.remainingMinutes;
        }
        return p0.copy(p1, p2, p3);
    }

    public final boolean component1()
    {
        return this.isCall;
    }

    public final String component2()
    {
        return this.msg;
    }

    public final Integer component3()
    {
        return this.remainingMinutes;
    }

    public final com.yunke.module_api.bean.CheckBalanceBean copy(boolean p1, String p2, Integer p3)
    {
        p2.getClass();
        this = new com.yunke.module_api.bean.CheckBalanceBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CheckBalanceBean)) {
                if (this.isCall == ((com.yunke.module_api.bean.CheckBalanceBean) p5).isCall) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msg, ((com.yunke.module_api.bean.CheckBalanceBean) p5).msg)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.remainingMinutes, ((com.yunke.module_api.bean.CheckBalanceBean) p5).remainingMinutes)) {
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

    public final String getMsg()
    {
        return this.msg;
    }

    public final Integer getRemainingMinutes()
    {
        return this.remainingMinutes;
    }

    public int hashCode()
    {
        int v3_1;
        int v0_4 = ax3.b((Boolean.hashCode(this.isCall) * 31), 31, this.msg);
        int v3_2 = this.remainingMinutes;
        if (v3_2 != 0) {
            v3_1 = v3_2.hashCode();
        } else {
            v3_1 = 0;
        }
        return (v0_4 + v3_1);
    }

    public final boolean isCall()
    {
        return this.isCall;
    }

    public String toString()
    {
        String v5_2 = this.remainingMinutes;
        StringBuilder v0_1 = ax3.u("CheckBalanceBean(isCall=", ", msg=", this.msg, ", remainingMinutes=", this.isCall);
        v0_1.append(v5_2);
        v0_1.append(")");
        return v0_1.toString();
    }
}
