package com.yunke.auxiliary.http.bean;
public final class SseErrorDetails {
    private final String error_code;

    public SseErrorDetails()
    {
        this(0, 1, 0);
        return;
    }

    public SseErrorDetails(String p1)
    {
        this.error_code = p1;
        return;
    }

    public synthetic SseErrorDetails(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.SseErrorDetails copy$default(com.yunke.auxiliary.http.bean.SseErrorDetails p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.error_code;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.error_code;
    }

    public final com.yunke.auxiliary.http.bean.SseErrorDetails copy(String p2)
    {
        return new com.yunke.auxiliary.http.bean.SseErrorDetails(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.auxiliary.http.bean.SseErrorDetails)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.error_code, ((com.yunke.auxiliary.http.bean.SseErrorDetails) p4).error_code)) {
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

    public final String getError_code()
    {
        return this.error_code;
    }

    public int hashCode()
    {
        int v0_0 = this.error_code;
        if (v0_0 != 0) {
            return v0_0.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        return new StringBuilder("SseErrorDetails(error_code=").append(this.error_code).append(")").toString();
    }
}
