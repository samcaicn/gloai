package com.yunke.helper.entity;
public final class AiCustomerProfileResultData {
    public static final int $stable = 8;
    private final java.util.List content;
    private final String title;

    static AiCustomerProfileResultData()
    {
        return;
    }

    public AiCustomerProfileResultData(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.title = p2;
        this.content = p3;
        return;
    }

    public static synthetic com.yunke.helper.entity.AiCustomerProfileResultData copy$default(com.yunke.helper.entity.AiCustomerProfileResultData p0, String p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.content;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.title;
    }

    public final java.util.List component2()
    {
        return this.content;
    }

    public final com.yunke.helper.entity.AiCustomerProfileResultData copy(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        return new com.yunke.helper.entity.AiCustomerProfileResultData(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.entity.AiCustomerProfileResultData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.helper.entity.AiCustomerProfileResultData) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.helper.entity.AiCustomerProfileResultData) p5).content)) {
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

    public final java.util.List getContent()
    {
        return this.content;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        return ((this.title.hashCode() * 31) + this.content.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.title;
        java.util.List v1 = this.content;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("AiCustomerProfileResultData(title=");
        v2_1.append(v0_0);
        v2_1.append(", content=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
