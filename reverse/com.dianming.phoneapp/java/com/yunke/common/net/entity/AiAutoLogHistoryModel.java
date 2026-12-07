package com.yunke.common.net.entity;
public final class AiAutoLogHistoryModel {
    private final String name;
    private final java.util.List value;

    public AiAutoLogHistoryModel(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "value");
        this.name = p2;
        this.value = p3;
        return;
    }

    public synthetic AiAutoLogHistoryModel(String p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.AiAutoLogHistoryModel copy$default(com.yunke.common.net.entity.AiAutoLogHistoryModel p0, String p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.value;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.name;
    }

    public final java.util.List component2()
    {
        return this.value;
    }

    public final com.yunke.common.net.entity.AiAutoLogHistoryModel copy(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "value");
        return new com.yunke.common.net.entity.AiAutoLogHistoryModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.AiAutoLogHistoryModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.common.net.entity.AiAutoLogHistoryModel) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.yunke.common.net.entity.AiAutoLogHistoryModel) p5).value)) {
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

    public final String getName()
    {
        return this.name;
    }

    public final java.util.List getValue()
    {
        return this.value;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.name;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return ((v0_1 * 31) + this.value.hashCode());
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AiAutoLogHistoryModel(name=");
        v0_1.append(this.name);
        v0_1.append(", value=");
        v0_1.append(this.value);
        v0_1.append(41);
        return v0_1.toString();
    }
}
