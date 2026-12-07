package com.yunke.module_auxiliary.http.bean;
public final class StreamResponse implements java.io.Serializable {
    private final String content;
    private final String error;
    private final String finish_reason;
    private final String role;

    public StreamResponse()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public StreamResponse(String p1, String p2, String p3, String p4)
    {
        this.content = p1;
        this.role = p2;
        this.finish_reason = p3;
        this.error = p4;
        return;
    }

    public synthetic StreamResponse(String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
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

    public static synthetic com.yunke.module_auxiliary.http.bean.StreamResponse copy$default(com.yunke.module_auxiliary.http.bean.StreamResponse p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.content;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.role;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.finish_reason;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.error;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.content;
    }

    public final String component2()
    {
        return this.role;
    }

    public final String component3()
    {
        return this.finish_reason;
    }

    public final String component4()
    {
        return this.error;
    }

    public final com.yunke.module_auxiliary.http.bean.StreamResponse copy(String p2, String p3, String p4, String p5)
    {
        return new com.yunke.module_auxiliary.http.bean.StreamResponse(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.StreamResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_auxiliary.http.bean.StreamResponse) p5).content)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.module_auxiliary.http.bean.StreamResponse) p5).role)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.finish_reason, ((com.yunke.module_auxiliary.http.bean.StreamResponse) p5).finish_reason)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.error, ((com.yunke.module_auxiliary.http.bean.StreamResponse) p5).error)) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final String getError()
    {
        return this.error;
    }

    public final String getFinish_reason()
    {
        return this.finish_reason;
    }

    public final String getRole()
    {
        return this.role;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.content;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        String v2_0;
        int v0_7 = (v0_6 * 31);
        String v2_4 = this.role;
        if (v2_4 != null) {
            v2_0 = v2_4.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        String v2_1 = this.finish_reason;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.error;
        if (v2_3 != null) {
            v1 = v2_3.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        return androidx.work.impl.f.t(androidx.constraintlayout.core.motion.utils.a.u("StreamResponse(content=", this.content, ", role=", this.role, ", finish_reason="), this.finish_reason, ", error=", this.error, ")");
    }
}
