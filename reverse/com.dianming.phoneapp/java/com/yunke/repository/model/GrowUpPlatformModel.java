package com.yunke.repository.model;
public final class GrowUpPlatformModel {
    private String platform;

    public GrowUpPlatformModel()
    {
        this(0, 1, 0);
        return;
    }

    public GrowUpPlatformModel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platform");
        this.platform = p2;
        return;
    }

    public synthetic GrowUpPlatformModel(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.repository.model.GrowUpPlatformModel copy$default(com.yunke.repository.model.GrowUpPlatformModel p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.platform;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.platform;
    }

    public final com.yunke.repository.model.GrowUpPlatformModel copy(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platform");
        return new com.yunke.repository.model.GrowUpPlatformModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.model.GrowUpPlatformModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.GrowUpPlatformModel) p4).platform)) {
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

    public final String getPlatform()
    {
        return this.platform;
    }

    public int hashCode()
    {
        return this.platform.hashCode();
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.platform;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("GrowUpPlatformModel(platform=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
