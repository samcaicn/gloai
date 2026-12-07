package com.yunke.auxiliary.http.bean;
public final class SseErrorBean {
    private final int code;
    private final Object data;
    private final com.yunke.auxiliary.http.bean.SseErrorDetails details;
    private final String message;

    public SseErrorBean()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public SseErrorBean(int p1, String p2, Object p3, com.yunke.auxiliary.http.bean.SseErrorDetails p4)
    {
        this.code = p1;
        this.message = p2;
        this.data = p3;
        this.details = p4;
        return;
    }

    public synthetic SseErrorBean(int p2, String p3, Object p4, com.yunke.auxiliary.http.bean.SseErrorDetails p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.SseErrorBean copy$default(com.yunke.auxiliary.http.bean.SseErrorBean p0, int p1, String p2, Object p3, com.yunke.auxiliary.http.bean.SseErrorDetails p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.message;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.data;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.details;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.code;
    }

    public final String component2()
    {
        return this.message;
    }

    public final Object component3()
    {
        return this.data;
    }

    public final com.yunke.auxiliary.http.bean.SseErrorDetails component4()
    {
        return this.details;
    }

    public final com.yunke.auxiliary.http.bean.SseErrorBean copy(int p2, String p3, Object p4, com.yunke.auxiliary.http.bean.SseErrorDetails p5)
    {
        return new com.yunke.auxiliary.http.bean.SseErrorBean(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.auxiliary.http.bean.SseErrorBean)) {
                if (this.code == ((com.yunke.auxiliary.http.bean.SseErrorBean) p5).code) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.auxiliary.http.bean.SseErrorBean) p5).message)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.auxiliary.http.bean.SseErrorBean) p5).data)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.details, ((com.yunke.auxiliary.http.bean.SseErrorBean) p5).details)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getCode()
    {
        return this.code;
    }

    public final Object getData()
    {
        return this.data;
    }

    public final com.yunke.auxiliary.http.bean.SseErrorDetails getDetails()
    {
        return this.details;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public int hashCode()
    {
        com.yunke.auxiliary.http.bean.SseErrorDetails v1_4;
        int v0_7 = (Integer.hashCode(this.code) * 31);
        com.yunke.auxiliary.http.bean.SseErrorDetails v1_3 = this.message;
        int v2 = 0;
        if (v1_3 != null) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        com.yunke.auxiliary.http.bean.SseErrorDetails v1_1;
        int v0_2 = ((v0_7 + v1_4) * 31);
        com.yunke.auxiliary.http.bean.SseErrorDetails v1_0 = this.data;
        if (v1_0 != null) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_4 = ((v0_2 + v1_1) * 31);
        com.yunke.auxiliary.http.bean.SseErrorDetails v1_2 = this.details;
        if (v1_2 != null) {
            v2 = v1_2.hashCode();
        }
        return (v0_4 + v2);
    }

    public String toString()
    {
        return new StringBuilder("SseErrorBean(code=").append(this.code).append(", message=").append(this.message).append(", data=").append(this.data).append(", details=").append(this.details).append(")").toString();
    }
}
