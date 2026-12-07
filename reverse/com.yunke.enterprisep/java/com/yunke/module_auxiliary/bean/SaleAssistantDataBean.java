package com.yunke.module_auxiliary.bean;
public final class SaleAssistantDataBean {
    private final com.yunke.module_auxiliary.bean.ClueDetailBean data;
    private final String inputType;

    public SaleAssistantDataBean(String p2, com.yunke.module_auxiliary.bean.ClueDetailBean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inputType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        this.inputType = p2;
        this.data = p3;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.bean.SaleAssistantDataBean copy$default(com.yunke.module_auxiliary.bean.SaleAssistantDataBean p0, String p1, com.yunke.module_auxiliary.bean.ClueDetailBean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.inputType;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.data;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.inputType;
    }

    public final com.yunke.module_auxiliary.bean.ClueDetailBean component2()
    {
        return this.data;
    }

    public final com.yunke.module_auxiliary.bean.SaleAssistantDataBean copy(String p2, com.yunke.module_auxiliary.bean.ClueDetailBean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inputType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        return new com.yunke.module_auxiliary.bean.SaleAssistantDataBean(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.bean.SaleAssistantDataBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.inputType, ((com.yunke.module_auxiliary.bean.SaleAssistantDataBean) p5).inputType)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.module_auxiliary.bean.SaleAssistantDataBean) p5).data)) {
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

    public final com.yunke.module_auxiliary.bean.ClueDetailBean getData()
    {
        return this.data;
    }

    public final String getInputType()
    {
        return this.inputType;
    }

    public int hashCode()
    {
        return (this.data.hashCode() + (this.inputType.hashCode() * 31));
    }

    public String toString()
    {
        String v0_0 = this.inputType;
        com.yunke.module_auxiliary.bean.ClueDetailBean v1 = this.data;
        StringBuilder v2_1 = new StringBuilder("SaleAssistantDataBean(inputType=");
        v2_1.append(v0_0);
        v2_1.append(", data=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
