package com.yunke.base.model;
public final class UploadUserConfigsRequest {
    private final java.util.List configs;

    public UploadUserConfigsRequest(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "configs");
        this.configs = p2;
        return;
    }

    public static synthetic com.yunke.base.model.UploadUserConfigsRequest copy$default(com.yunke.base.model.UploadUserConfigsRequest p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.configs;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.configs;
    }

    public final com.yunke.base.model.UploadUserConfigsRequest copy(java.util.List p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "configs");
        com.yunke.base.model.UploadUserConfigsRequest v0_1 = new com.yunke.base.model.UploadUserConfigsRequest;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.base.model.UploadUserConfigsRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.configs, ((com.yunke.base.model.UploadUserConfigsRequest) p4).configs)) {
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

    public final java.util.List getConfigs()
    {
        return this.configs;
    }

    public int hashCode()
    {
        return this.configs.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.configs;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("UploadUserConfigsRequest(configs=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
