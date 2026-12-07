package com.yunke.repository.db.table;
public final class WxzConfigModel {
    private final String config;

    public WxzConfigModel()
    {
        this(0, 1, 0);
        return;
    }

    public WxzConfigModel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "config");
        this.config = p2;
        return;
    }

    public synthetic WxzConfigModel(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.repository.db.table.WxzConfigModel copy$default(com.yunke.repository.db.table.WxzConfigModel p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.config;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.config;
    }

    public final com.yunke.repository.db.table.WxzConfigModel copy(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "config");
        return new com.yunke.repository.db.table.WxzConfigModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.db.table.WxzConfigModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.config, ((com.yunke.repository.db.table.WxzConfigModel) p4).config)) {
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

    public final String getConfig()
    {
        return this.config;
    }

    public int hashCode()
    {
        return this.config.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.config;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("WxzConfigModel(config=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
