package com.yunke.module_api.bean;
public final class OrderBean implements java.io.Serializable {
    private final String lastToSeaOrder;

    public OrderBean(String p1)
    {
        p1.getClass();
        this.lastToSeaOrder = p1;
        return;
    }

    public static synthetic com.yunke.module_api.bean.OrderBean copy$default(com.yunke.module_api.bean.OrderBean p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.lastToSeaOrder;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.lastToSeaOrder;
    }

    public final com.yunke.module_api.bean.OrderBean copy(String p1)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.OrderBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.OrderBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastToSeaOrder, ((com.yunke.module_api.bean.OrderBean) p4).lastToSeaOrder)) {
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

    public final String getLastToSeaOrder()
    {
        return this.lastToSeaOrder;
    }

    public int hashCode()
    {
        return this.lastToSeaOrder.hashCode();
    }

    public String toString()
    {
        return ee.i("OrderBean(lastToSeaOrder=", this.lastToSeaOrder, ")");
    }
}
