package com.yunke.module_api.bean;
public final class KhbStatusResponse implements java.io.Serializable, com.yunke.module_api.bean.KhbEnvelope {
    private final boolean bound;
    private final com.yunke.module_api.bean.KhbDeviceBean device;
    private final String error;
    private final String message;
    private final boolean ok;
    private final int ver;

    public KhbStatusResponse()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public KhbStatusResponse(boolean p1, String p2, String p3, boolean p4, com.yunke.module_api.bean.KhbDeviceBean p5, int p6)
    {
        this.ok = p1;
        this.error = p2;
        this.message = p3;
        this.bound = p4;
        this.device = p5;
        this.ver = p6;
        return;
    }

    public synthetic KhbStatusResponse(boolean p3, String p4, String p5, boolean p6, com.yunke.module_api.bean.KhbDeviceBean p7, int p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p3 = 0;
        }
        if ((p9 & 2) != 0) {
            p4 = 0;
        }
        if ((p9 & 4) != 0) {
            p5 = 0;
        }
        if ((p9 & 8) != 0) {
            p6 = 0;
        }
        if ((p9 & 16) != 0) {
            p7 = 0;
        }
        if ((p9 & 32) != 0) {
            p8 = 0;
        }
        this(p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.module_api.bean.KhbStatusResponse copy$default(com.yunke.module_api.bean.KhbStatusResponse p0, boolean p1, String p2, String p3, boolean p4, com.yunke.module_api.bean.KhbDeviceBean p5, int p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.ok;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.error;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.message;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.bound;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.device;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.ver;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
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
        return this.bound;
    }

    public final com.yunke.module_api.bean.KhbDeviceBean component5()
    {
        return this.device;
    }

    public final int component6()
    {
        return this.ver;
    }

    public final com.yunke.module_api.bean.KhbStatusResponse copy(boolean p1, String p2, String p3, boolean p4, com.yunke.module_api.bean.KhbDeviceBean p5, int p6)
    {
        return new com.yunke.module_api.bean.KhbStatusResponse(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.KhbStatusResponse)) {
                if (this.ok == ((com.yunke.module_api.bean.KhbStatusResponse) p5).ok) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.error, ((com.yunke.module_api.bean.KhbStatusResponse) p5).error)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_api.bean.KhbStatusResponse) p5).message)) {
                            if (this.bound == ((com.yunke.module_api.bean.KhbStatusResponse) p5).bound) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.device, ((com.yunke.module_api.bean.KhbStatusResponse) p5).device)) {
                                    if (this.ver == ((com.yunke.module_api.bean.KhbStatusResponse) p5).ver) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final boolean getBound()
    {
        return this.bound;
    }

    public final com.yunke.module_api.bean.KhbDeviceBean getDevice()
    {
        return this.device;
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

    public final int getVer()
    {
        return this.ver;
    }

    public int hashCode()
    {
        com.yunke.module_api.bean.KhbDeviceBean v2_0;
        int v0_9 = (Boolean.hashCode(this.ok) * 31);
        com.yunke.module_api.bean.KhbDeviceBean v2_5 = this.error;
        int v3 = 0;
        if (v2_5 != null) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        com.yunke.module_api.bean.KhbDeviceBean v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        com.yunke.module_api.bean.KhbDeviceBean v2_1 = this.message;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_6 = qq0.c(((v0_2 + v2_2) * 31), 31, this.bound);
        com.yunke.module_api.bean.KhbDeviceBean v2_4 = this.device;
        if (v2_4 != null) {
            v3 = v2_4.hashCode();
        }
        return (Integer.hashCode(this.ver) + ((v0_6 + v3) * 31));
    }

    public String toString()
    {
        String v2 = this.message;
        boolean v3 = this.bound;
        com.yunke.module_api.bean.KhbDeviceBean v4 = this.device;
        String v8_3 = this.ver;
        StringBuilder v0_1 = ax3.u("KhbStatusResponse(ok=", ", error=", this.error, ", message=", this.ok);
        qq0.y(v0_1, v2, ", bound=", v3, ", device=");
        v0_1.append(v4);
        v0_1.append(", ver=");
        v0_1.append(v8_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
