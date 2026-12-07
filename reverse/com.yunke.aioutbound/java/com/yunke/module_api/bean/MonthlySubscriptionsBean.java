package com.yunke.module_api.bean;
public final class MonthlySubscriptionsBean implements java.io.Serializable {
    private final int deductStrategy;
    private final java.util.List subscriptions;

    public MonthlySubscriptionsBean()
    {
        this(0, 0, 3, 0);
        return;
    }

    public MonthlySubscriptionsBean(int p1, java.util.List p2)
    {
        this.deductStrategy = p1;
        this.subscriptions = p2;
        return;
    }

    public synthetic MonthlySubscriptionsBean(int p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.module_api.bean.MonthlySubscriptionsBean copy$default(com.yunke.module_api.bean.MonthlySubscriptionsBean p0, int p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.deductStrategy;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.subscriptions;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.deductStrategy;
    }

    public final java.util.List component2()
    {
        return this.subscriptions;
    }

    public final com.yunke.module_api.bean.MonthlySubscriptionsBean copy(int p1, java.util.List p2)
    {
        this = new com.yunke.module_api.bean.MonthlySubscriptionsBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.MonthlySubscriptionsBean)) {
                if (this.deductStrategy == ((com.yunke.module_api.bean.MonthlySubscriptionsBean) p5).deductStrategy) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.subscriptions, ((com.yunke.module_api.bean.MonthlySubscriptionsBean) p5).subscriptions)) {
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

    public final int getDeductStrategy()
    {
        return this.deductStrategy;
    }

    public final java.util.List getSubscriptions()
    {
        return this.subscriptions;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (Integer.hashCode(this.deductStrategy) * 31);
        int v1_1 = this.subscriptions;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public String toString()
    {
        String v0_0 = this.deductStrategy;
        String v3_1 = this.subscriptions;
        StringBuilder v1_1 = new StringBuilder("MonthlySubscriptionsBean(deductStrategy=");
        v1_1.append(v0_0);
        v1_1.append(", subscriptions=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
