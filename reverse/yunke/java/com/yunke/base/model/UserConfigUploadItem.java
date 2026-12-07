package com.yunke.base.model;
public final class UserConfigUploadItem {
    private final String key;
    private final String value;

    public UserConfigUploadItem(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "value");
        this.key = p2;
        this.value = p3;
        return;
    }

    public static synthetic com.yunke.base.model.UserConfigUploadItem copy$default(com.yunke.base.model.UserConfigUploadItem p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.key;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.value;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.key;
    }

    public final String component2()
    {
        return this.value;
    }

    public final com.yunke.base.model.UserConfigUploadItem copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "value");
        com.yunke.base.model.UserConfigUploadItem v0_2 = new com.yunke.base.model.UserConfigUploadItem;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.UserConfigUploadItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.base.model.UserConfigUploadItem) p5).key)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.yunke.base.model.UserConfigUploadItem) p5).value)) {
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

    public final String getKey()
    {
        return this.key;
    }

    public final String getValue()
    {
        return this.value;
    }

    public int hashCode()
    {
        return ((this.key.hashCode() * 31) + this.value.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.key;
        String v3_1 = this.value;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("UserConfigUploadItem(key=");
        v1_1.append(v0_0);
        v1_1.append(", value=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
