package com.yunke.base.model;
public final class UserConfigUploadResponse {
    private final Integer count;

    public UserConfigUploadResponse()
    {
        this(0, 1, 0);
        return;
    }

    public UserConfigUploadResponse(Integer p1)
    {
        this.count = p1;
        return;
    }

    public synthetic UserConfigUploadResponse(Integer p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.base.model.UserConfigUploadResponse copy$default(com.yunke.base.model.UserConfigUploadResponse p0, Integer p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.count;
        }
        return p0.copy(p1);
    }

    public final Integer component1()
    {
        return this.count;
    }

    public final com.yunke.base.model.UserConfigUploadResponse copy(Integer p1)
    {
        this = new com.yunke.base.model.UserConfigUploadResponse;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.base.model.UserConfigUploadResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.count, ((com.yunke.base.model.UserConfigUploadResponse) p4).count)) {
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

    public final Integer getCount()
    {
        return this.count;
    }

    public int hashCode()
    {
        int v0_1 = this.count;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.count;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("UserConfigUploadResponse(count=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
