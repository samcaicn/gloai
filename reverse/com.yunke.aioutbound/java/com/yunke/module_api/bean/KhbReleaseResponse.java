package com.yunke.module_api.bean;
public final class KhbReleaseResponse implements java.io.Serializable, com.yunke.module_api.bean.KhbEnvelope {
    private final String error;
    private final String message;
    private final boolean ok;
    private final boolean released;

    public KhbReleaseResponse()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public KhbReleaseResponse(boolean p1, String p2, String p3, boolean p4)
    {
        this.ok = p1;
        this.error = p2;
        this.message = p3;
        this.released = p4;
        return;
    }

    public synthetic KhbReleaseResponse(boolean p3, String p4, String p5, boolean p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p3 = 0;
        }
        if ((p7 & 2) != 0) {
            p4 = 0;
        }
        if ((p7 & 4) != 0) {
            p5 = 0;
        }
        if ((p7 & 8) != 0) {
            p6 = 0;
        }
        this(p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.module_api.bean.KhbReleaseResponse copy$default(com.yunke.module_api.bean.KhbReleaseResponse p0, boolean p1, String p2, String p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.ok;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.error;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.message;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.released;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final boolean component1()
    {
        return this.ok;
    }

    public final String component2()
    {
        return this.error;
    }

    public final String component3()
    {
        return this.message;
    }

    public final boolean component4()
    {
        return this.released;
    }

    public final com.yunke.module_api.bean.KhbReleaseResponse copy(boolean p1, String p2, String p3, boolean p4)
    {
        this = new com.yunke.module_api.bean.KhbReleaseResponse;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.KhbReleaseResponse)) {
                if (this.ok == ((com.yunke.module_api.bean.KhbReleaseResponse) p5).ok) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.error, ((com.yunke.module_api.bean.KhbReleaseResponse) p5).error)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_api.bean.KhbReleaseResponse) p5).message)) {
                            if (this.released == ((com.yunke.module_api.bean.KhbReleaseResponse) p5).released) {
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

    public String getError()
    {
        return this.error;
    }

    public String getMessage()
    {
        return this.message;
    }

    public boolean getOk()
    {
        return this.ok;
    }

    public final boolean getReleased()
    {
        return this.released;
    }

    public int hashCode()
    {
        String v1_2;
        int v0_6 = (Boolean.hashCode(this.ok) * 31);
        String v1_1 = this.error;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_2 = ((v0_6 + v1_2) * 31);
        String v1_0 = this.message;
        if (v1_0 != null) {
            v2 = v1_0.hashCode();
        }
        return (Boolean.hashCode(this.released) + ((v0_2 + v2) * 31));
    }

    public String toString()
    {
        String v2 = this.message;
        String v6_3 = this.released;
        StringBuilder v0_1 = ax3.u("KhbReleaseResponse(ok=", ", error=", this.error, ", message=", this.ok);
        v0_1.append(v2);
        v0_1.append(", released=");
        v0_1.append(v6_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
